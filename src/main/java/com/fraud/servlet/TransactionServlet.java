package com.fraud.servlet;

import com.fraud.db.TransactionDAO;
import com.fraud.engine.FraudDetectionEngine;
import com.fraud.model.Transaction;
import com.google.gson.Gson;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@WebServlet("/api/transactions")
public class TransactionServlet extends HttpServlet {
    private final TransactionDAO dao = new TransactionDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        List<Transaction> transactions = dao.getAllTransactions();
        resp.getWriter().write(gson.toJson(transactions));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            String accountId = req.getParameter("accountId");
            double amount = Double.parseDouble(req.getParameter("amount"));
            String location = req.getParameter("location");

            String txnId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            Transaction txn = new Transaction(txnId, accountId, amount, location);

            int recentCount = dao.countRecentTransactions(accountId);
            FraudDetectionEngine.evaluate(txn, recentCount);
            dao.saveTransaction(txn);

            resp.getWriter().write(gson.toJson(txn));
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\": \"Invalid transaction input: " + e.getMessage() + "\"}");
        }
    }
}
