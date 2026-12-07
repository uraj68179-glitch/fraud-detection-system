package com.fraud.servlet;

import com.fraud.engine.FraudDetectionEngine;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/config")
public class ConfigServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        String json = String.format(
            "{\"highAmountThreshold\": %.2f, \"reviewThreshold\": %d, \"fraudThreshold\": %d}",
            FraudDetectionEngine.highAmountThreshold,
            FraudDetectionEngine.reviewThreshold,
            FraudDetectionEngine.fraudThreshold
        );
        resp.getWriter().write(json);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String mode = req.getParameter("mode");
        if ("STRICT".equalsIgnoreCase(mode)) {
            FraudDetectionEngine.highAmountThreshold = 25000.0;
            FraudDetectionEngine.reviewThreshold = 30;
            FraudDetectionEngine.fraudThreshold = 60;
        } else if ("RELAXED".equalsIgnoreCase(mode)) {
            FraudDetectionEngine.highAmountThreshold = 100000.0;
            FraudDetectionEngine.reviewThreshold = 55;
            FraudDetectionEngine.fraudThreshold = 85;
        } else {
            FraudDetectionEngine.highAmountThreshold = 50000.0;
            FraudDetectionEngine.reviewThreshold = 40;
            FraudDetectionEngine.fraudThreshold = 75;
        }

        resp.getWriter().write("{\"success\": true, \"mode\": \"" + mode + "\"}");
    }
}
