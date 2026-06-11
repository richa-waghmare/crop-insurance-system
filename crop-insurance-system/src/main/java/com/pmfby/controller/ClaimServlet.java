package com.pmfby.controller;

import com.google.gson.Gson;
import com.pmfby.model.Claim;
import com.pmfby.dao.ClaimDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servlet to handle crop insurance claims
 */
@WebServlet(name = "ClaimServlet", urlPatterns = {"/api/claim", "/api/claims", "/api/claim-stats"})
public class ClaimServlet extends HttpServlet {
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String action = request.getParameter("action");

            if ("submitClaim".equals(action)) {
                int policyId = Integer.parseInt(request.getParameter("policyId"));
                int farmerId = Integer.parseInt(request.getParameter("farmerId"));
                String lossType = request.getParameter("lossType");
                String description = request.getParameter("description");
                String estimatedLoss = request.getParameter("estimatedLoss");

                Claim claim = new Claim();
                claim.setPolicyId(policyId);
                claim.setFarmerId(farmerId);
                claim.setClaimNumber("CLM-" + System.currentTimeMillis());
                claim.setClaimDate(LocalDate.now());
                claim.setLossType(lossType);
                claim.setLossDescription(description);
                claim.setEstimatedLossPercentage(new BigDecimal(estimatedLoss));
                claim.setStatus("SUBMITTED");

                int claimId = ClaimDAO.createClaim(claim);
                
                Map<String, Object> result = new HashMap<>();
                result.put("success", claimId > 0);
                result.put("claimId", claimId);
                result.put("message", claimId > 0 ? "Claim submitted successfully" : "Failed to submit claim");

                out.println(gson.toJson(result));

            } else if ("updateStatus".equals(action)) {
                int claimId = Integer.parseInt(request.getParameter("claimId"));
                String status = request.getParameter("status");

                boolean updated = ClaimDAO.updateClaimStatus(claimId, status);
                
                Map<String, Object> result = new HashMap<>();
                result.put("success", updated);
                result.put("message", updated ? "Status updated successfully" : "Failed to update status");

                out.println(gson.toJson(result));
            }

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", e.getMessage());
            out.println(gson.toJson(error));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String action = request.getParameter("action");

            if ("pending".equals(action)) {
                List<Claim> claims = ClaimDAO.getPendingClaims();
                out.println(gson.toJson(claims));

            } else if ("byFarmer".equals(action)) {
                int farmerId = Integer.parseInt(request.getParameter("farmerId"));
                List<Claim> claims = ClaimDAO.getClaimsByFarmerId(farmerId);
                out.println(gson.toJson(claims));

            } else if ("statistics".equals(action)) {
                Map<String, Object> stats = ClaimDAO.getClaimStatistics();
                out.println(gson.toJson(stats));

            } else if ("avgProcessing".equals(action)) {
                int days = ClaimDAO.getAverageProcessingDays();
                Map<String, Object> result = new HashMap<>();
                result.put("averageProcessingDays", days);
                out.println(gson.toJson(result));

            } else {
                int claimId = Integer.parseInt(request.getParameter("claimId"));
                Claim claim = ClaimDAO.getClaimById(claimId);
                if (claim != null) {
                    out.println(gson.toJson(claim));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    Map<String, Object> error = new HashMap<>();
                    error.put("message", "Claim not found");
                    out.println(gson.toJson(error));
                }
            }

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", e.getMessage());
            out.println(gson.toJson(error));
        }
    }
}
