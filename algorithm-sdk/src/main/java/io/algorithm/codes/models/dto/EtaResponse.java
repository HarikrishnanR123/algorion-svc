package io.algorithm.codes.models.dto;

/*
============================================================
EtaResponse DTO
============================================================

Purpose:
--------
Response payload for GET /api/route/eta endpoint.

Contains:
• Estimated time in minutes
• Human-readable label for display

The 1.5 multiplier (weight-to-minutes conversion) is
a business rule that belongs in backend config.

Example Response:
{
    "etaMinutes": 18,
    "label": "~18 min"
}

When arrived:
{
    "etaMinutes": 0,
    "label": "Arrived"
}
*/
public class EtaResponse {

    /*
    Estimated time of arrival in minutes.
    Calculated as: ceil((totalWeight - visitedWeight) * 1.5)
    */
    private int etaMinutes;

    /*
    Human-readable label for UI display.
    Format: "~X min" or "Arrived" when complete.
    */
    private String label;


    public EtaResponse() {}

    public EtaResponse(int etaMinutes, String label) {
        this.etaMinutes = etaMinutes;
        this.label = label;
    }


    // Getters
    public int getEtaMinutes() { return etaMinutes; }
    public String getLabel() { return label; }

    // Setters
    public void setEtaMinutes(int etaMinutes) { this.etaMinutes = etaMinutes; }
    public void setLabel(String label) { this.label = label; }
}