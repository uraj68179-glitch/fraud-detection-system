document.addEventListener('DOMContentLoaded', () => {
    loadTransactions();
    loadConfig();

    // Submit New Transaction
    document.getElementById('txnForm').addEventListener('submit', async (e) => {
        e.preventDefault();
        const formData = new URLSearchParams(new FormData(e.target));
        const res = await fetch('api/transactions', {
            method: 'POST',
            body: formData
        });
        const txn = await res.json();

        const resultBox = document.getElementById('latestResult');
        resultBox.classList.remove('hidden');
        if (txn.error) {
            resultBox.innerHTML = `<strong>Error:</strong> ${txn.error}`;
        } else {
            resultBox.innerHTML = `
                <strong>${txn.txnId}</strong> evaluated ➔ 
                <span class="badge badge-${txn.status}">${txn.status}</span> 
                (Risk Score: <strong>${txn.riskScore}/100</strong>)<br>
                <small>${txn.alertMessage}</small>
            `;
            loadTransactions();
        }
    });

    // Switch Sensitivity Mode
    document.querySelectorAll('.mode-btn').forEach(btn => {
        btn.addEventListener('click', async () => {
            document.querySelectorAll('.mode-btn').forEach(b => b.classList.remove('active'));
            btn.classList.add('active');

            const mode = btn.dataset.mode;
            await fetch('api/config', {
                method: 'POST',
                body: new URLSearchParams({ mode })
            });
            loadConfig();
        });
    });

    document.getElementById('refreshBtn').addEventListener('click', loadTransactions);
});

async function loadConfig() {
    const res = await fetch('api/config');
    const cfg = await res.json();
    document.getElementById('cfgAmount').textContent = cfg.highAmountThreshold;
    document.getElementById('cfgReview').textContent = cfg.reviewThreshold;
    document.getElementById('cfgFraud').textContent = cfg.fraudThreshold;
}

async function loadTransactions() {
    const res = await fetch('api/transactions');
    const list = await res.json();

    let safe = 0, review = 0, fraud = 0;
    const tbody = document.getElementById('txnTableBody');

    if (!list || list.length === 0) {
        tbody.innerHTML = '<tr><td colspan="7" class="empty-cell">No transactions recorded yet. Simulate one above!</td></tr>';
    } else {
        tbody.innerHTML = list.map(t => {
            if (t.status === 'SAFE') safe++;
            else if (t.status === 'MANUAL_REVIEW') review++;
            else if (t.status === 'FRAUDULENT') fraud++;

            return `
                <tr>
                    <td><strong>${t.txnId}</strong></td>
                    <td>${t.accountId}</td>
                    <td>₹${Number(t.amount).toLocaleString('en-IN')}</td>
                    <td>${t.location}</td>
                    <td><strong>${t.riskScore}</strong> / 100</td>
                    <td><span class="badge badge-${t.status}">${t.status}</span></td>
                    <td>${t.alertMessage}</td>
                </tr>
            `;
        }).join('');
    }

    document.getElementById('totalCount').textContent = list.length;
    document.getElementById('safeCount').textContent = safe;
    document.getElementById('reviewCount').textContent = review;
    document.getElementById('fraudCount').textContent = fraud;
}