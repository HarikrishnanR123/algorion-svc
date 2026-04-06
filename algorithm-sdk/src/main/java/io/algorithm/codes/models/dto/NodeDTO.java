package io.algorithm.codes.models.dto;

import io.algorithm.codes.models.Location;

/*
============================================================
NodeDTO (Data Transfer Object)
============================================================

Purpose:
Represents a location node optimized for API responses.

Contains coordinates embedded directly so frontend
can render without additional lookups.

Used in:
- MSTResponse.nodes list
- EdgeDTO.from and EdgeDTO.to fields
*/
public class NodeDTO {

    private int id;
    private double x;
    private double y;

    public NodeDTO() {}

    public NodeDTO(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    /*
    Factory method for converting Location to NodeDTO.

    Example:
    Location village = new Location(1, 12.0, 11.0);
    NodeDTO dto = NodeDTO.from(village);
    */
    public static NodeDTO from(Location location) {
        return new NodeDTO(
            location.getId(),
            location.getX(),
            location.getY()
        );
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
}