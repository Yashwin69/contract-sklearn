package com.example.contractweb.model;

import java.util.Map;

public class Report {

    public String clause_detected;
    public double confidence;
    public int risk_score;
    public Map<String, Double> all_scores;

    // ====== SIMPLE EXPLANATIONS FOR CLAUSES ======
    private String explain(String clause) {
        // Mapping CUAD labels ➝ simple meaning
        return switch (clause) {
            case "Minimum Commitment" -> 
                "You may have to buy a minimum amount regularly, even if you don’t need it.";
            case "Revenue/Profit Sharing" ->
                "You must share part of the money you earn with the other party.";
            case "Cap On Liability" ->
                "There is a limit on how much each side must pay if something goes wrong.";
            case "License Grant" ->
                "You can use their technology/content, but only under certain rules.";
            case "Liquidated Damages" ->
                "You must pay a fixed penalty amount if you break the agreement.";
            case "Audit Rights" ->
                "They can check your records or operations to ensure compliance.";
            case "Post-Termination Services" ->
                "You must continue doing certain tasks even after the contract ends.";
            case "Exclusivity" ->
                "You cannot work with competitors or alternative providers.";
            case "Effective Date" ->
                "The day from which the contract starts working.";
            case "Expiration Date" ->
                "The day when the contract ends.";
            case "Termination For Convenience" ->
                "A party may end the contract without giving any special reason.";
            default -> 
                "This is a standard legal clause. Review if it affects your obligations.";
        };
    }

    // ====== FORMAT REPORT ======
    public String getFormattedReport() {

        StringBuilder sb = new StringBuilder();

        sb.append("============================================================\n");
        sb.append("                 CONTRACT ANALYSIS REPORT                   \n");
        sb.append("============================================================\n\n");

        sb.append("📄 Clause Identified:\n");
        sb.append(clause_detected).append("\n\n");

        sb.append("🎯 What this means (simple):\n");
        sb.append(explain(clause_detected)).append("\n\n");

        sb.append("📊 Confidence Score:\n");
        sb.append(String.format("%.2f%%\n\n", confidence * 100));

        sb.append("⚠️ Risk Assessment:\n");
        String riskLabel = (risk_score > 80 ? "HIGH RISK" :
                            risk_score > 50 ? "MEDIUM RISK" :
                            "LOW RISK");

        sb.append(riskLabel).append(" (").append(risk_score).append(" / 100)\n\n");

        sb.append("------------------------------------------------------------\n");
        sb.append("CLAUSE PROBABILITY BREAKDOWN (Simplified)\n");
        sb.append("------------------------------------------------------------\n");

        if (all_scores != null) {
            for (var e : all_scores.entrySet()) {
                double val = e.getValue() * 100;
                if (val < 2) continue; // group under “Others” later

                sb.append(String.format(
                    "%s (%s) ............ %.2f%%\n",
                    e.getKey(),
                    explainShort(e.getKey()),
                    val
                ));
            }
        }

        sb.append("Others ...................................................... <2%\n");
        sb.append("------------------------------------------------------------\n\n");

        sb.append("⚡ Final Recommendation:\n");
        sb.append("This contract contains a **").append(clause_detected).append("** clause.\n\n");
        sb.append("You should:\n");
        sb.append("• Review if the obligations are realistic and affordable\n");
        sb.append("• Negotiate flexibility or limits if necessary\n");
        sb.append("• Consult a lawyer for large financial commitments\n\n");
        sb.append("============================================================\n");

        return sb.toString();
    }

    // ===== Short explanations for probability table =====
    private String explainShort(String clause) {
        return switch (clause) {
            case "Minimum Commitment" -> "minimum purchase obligations";
            case "Revenue/Profit Sharing" -> "sharing earnings";
            case "Cap On Liability" -> "limit on claims";
            case "License Grant" -> "permission to use tech";
            case "Liquidated Damages" -> "fixed penalty fees";
            case "Audit Rights" -> "right to check records";
            case "Post-Termination Services" -> "duties after ending";
            case "Exclusivity" -> "exclusive restrictions";
            case "Effective Date" -> "start date";
            case "Expiration Date" -> "end date";
            case "Termination For Convenience" -> "end anytime";
            default -> "standard clause";
        };
    }
}
