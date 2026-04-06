package io.algorithm.codes.models.dto;

/*
============================================================
EtaRequest DTO
============================================================

Purpose:
--------
Request payload for GET /api/route/eta endpoint.

Used by tracker panel to calculate estimated time of arrival
based on route progress.

Contains:
• Total weight of the entire route
• Weight of visited/completed portions

Example Request:
{
    "totalWeight": 20.5,
    "visitedWeight": 8.2
}
*/
public class EtaRequest {

    /*
    Total weight (distance) of the entire route.
    Sum of all edge weights in the MST.
    */
    private double totalWeight;

    /*
    Weight (distance) of completed/visited portions.
    Sum of edge weights for visited nodes.
    */
    private double visitedWeight;


    public EtaRequest() {}

    public EtaRequest(double totalWeight, double visitedWeight) {
        this.totalWeight = totalWeight;
        this.visitedWeight = visitedWeight;
    }


    // Getters
    public double getTotalWeight() { return totalWeight; }
    public double getVisitedWeight() { return visitedWeight; }

    // Setters
    public void setTotalWeight(double totalWeight) { this.totalWeight = totalWeight; }
    public void setVisitedWeight(double visitedWeight) { this.visitedWeight = visitedWeight; }
}