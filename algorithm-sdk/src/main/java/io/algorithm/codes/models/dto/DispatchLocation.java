package io.algorithm.codes.models.dto;

/*
============================================================
DispatchLocation DTO
============================================================

Purpose:
--------
Represents a location in dispatch notification context.
Used for center location and route nodes.

Contains x, y coordinates for mapping/visualization.
*/
public class DispatchLocation {

    private double x;
    private double y;

    public DispatchLocation() {}

    public DispatchLocation(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Getters
    public double getX() { return x; }
    public double getY() { return y; }

    // Setters
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
}