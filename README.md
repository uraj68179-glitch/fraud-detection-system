# AI Fraud Detection System (Web Application)

A real-time rule-based transaction risk scoring and anomaly detection web application built using Java Servlets, JDBC, MySQL, Apache Tomcat, and a responsive HTML/CSS/JS admin dashboard.

## Developer Details
- **Name:** Priyanshu Kumar Singh
- **Department:** B.Tech Computer Science and Engineering (2nd Year, Section 20)
- **Institution:** Galgotias University, Greater Noida
- **Admission No:** 25SCSE1010355

## Tech Stack
- **Backend:** Java 21, Java Servlets (`javax.servlet`), Gson, Maven
- **Database:** MySQL (JDBC)
- **Server:** Apache Tomcat 8.5 (XAMPP)
- **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API)

## Core Features
1. **Multi-Factor Risk Scoring Engine (`FraudDetectionEngine`):**
   - **Amount Anomaly:** Flags transactions exceeding configurable thresholds (`₹50,000` default, `₹1,00,000` extreme).
   - **Geo-Location Verification:** Detects transactions originating outside verified safe cities.
   - **Velocity Check:** Tracks rapid consecutive transactions within a 10-minute window via SQL.
2. **Dynamic Sensitivity Modes (`ConfigServlet`):**
   - Switch between `RELAXED`, `BALANCED`, and `STRICT` detection thresholds live from the dashboard.
3. **Real-Time Audit Log & KPI Dashboard:**
   - Live counters for Scanned, Verified Safe, Manual Review, and Blocked Fraud transactions stored in MySQL.

## Setup & Deployment
1. Import `database.sql` into MySQL (`phpMyAdmin` or MySQL CLI).
2. Build the WAR package:
   ```bash
   mvn clean package