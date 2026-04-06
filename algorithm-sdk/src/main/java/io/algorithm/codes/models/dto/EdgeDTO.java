package io.algorithm.codes.models.dto;

/*
============================================================
EdgeDTO (Data Transfer Object)
============================================================

Purpose:
Represents a connection between two nodes with full
coordinate information embedded.

Frontend Benefit:
No need to lookup node coordinates separately.
Can directly render the edge using from/to coordinates.

Example JSON output:
{
    "from": { "id": 0, "x": 10.0, "y": 10.0 },
    "to": { "id": 3, "x": 11.0, "y": 9.0 },
    "weight": 1.41
}
*/
public class EdgeDTO {

    private NodeDTO from;
    private NodeDTO to;
    private double weight;

    public EdgeDTO() {}

    public EdgeDTO(NodeDTO from, NodeDTO to, double weight) {
        this.from = from;
        this.to = to;
        // Round to 2 decimal places for clean display
        this.weight = Math.round(weight * 100.0) / 100.0;
    }

    // Getters and Setters
    public NodeDTO getFrom() { return from; }
    public void setFrom(NodeDTO from) { this.from = from; }

    public NodeDTO getTo() { return to; }
    public void setTo(NodeDTO to) { this.to = to; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}