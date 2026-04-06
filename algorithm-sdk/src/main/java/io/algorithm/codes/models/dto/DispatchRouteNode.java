package io.algorithm.codes.models.dto;

/*
============================================================
DispatchRouteNode DTO
============================================================

Purpose:
--------
Represents a node in the optimized dispatch route.

Contains:
• Node ID (0 = center, 1+ = users)
• Coordinates for route visualization
*/
public class DispatchRouteNode {

    private int id;
    private double x;
    private double y;

    public DispatchRouteNode() {}

    public DispatchRouteNode(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    // Getters
    public int getId() { return id; }
    public double getX() { return x; }
    public double getY() { return y; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
}