package io.algorithm.codes.models.dto;

/*
============================================================
RouteSummaryDTO (Data Transfer Object)
============================================================

Purpose:
Contains metadata about the computed MST route.

Useful for UI display:
- Total distance to cover
- Number of villages being served
- Number of route segments
- Priority level used

Example JSON output:
{
    "totalWeight": 14.60,
    "nodeCount": 5,
    "edgeCount": 4,
    "priority": "HIGH"
}
*/
public class RouteSummaryDTO {

    private double totalWeight;
    private int nodeCount;
    private int edgeCount;
    private String priority;

    public RouteSummaryDTO() {}

    public RouteSummaryDTO(double totalWeight, int nodeCount,
                           int edgeCount, String priority) {
        // Round to 2 decimal places
        this.totalWeight = Math.round(totalWeight * 100.0) / 100.0;
        this.nodeCount = nodeCount;
        this.edgeCount = edgeCount;
        this.priority = priority;
    }

    // Getters and Setters
    public double getTotalWeight() { return totalWeight; }
    public void setTotalWeight(double totalWeight) {
        this.totalWeight = totalWeight;
    }

    public int getNodeCount() { return nodeCount; }
    public void setNodeCount(int nodeCount) {
        this.nodeCount = nodeCount;
    }

    public int getEdgeCount() { return edgeCount; }
    public void setEdgeCount(int edgeCount) {
        this.edgeCount = edgeCount;
    }

    public String getPriority() { return priority; }
    public void setPriority(String priority) {
        this.priority = priority;
    }
}