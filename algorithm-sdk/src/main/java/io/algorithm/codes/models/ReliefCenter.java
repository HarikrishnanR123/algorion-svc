package io.algorithm.codes.models;

import java.util.List;

/*
============================================================
ReliefCenter Model (Disaster Relief System)
============================================================

Purpose:
--------
Represents a disaster relief center/hub that can distribute
supplies to affected areas.

A relief center contains:
• Geographic coordinates for routing calculations
• Available resources (medical, water, food, shelter)
• Identifying information (name, ID)

This model replaces the hardcoded RELIEF_CENTERS[] array
that was previously in the Angular frontend.

Example centers:
• Main Relief Center at (10, 10)
• North Relief Hub at (5, 20)
• East Emergency Depot at (25, 8)
*/
public class ReliefCenter {

    /*
    Unique identifier for the relief center.
    Used for routing and assignment operations.
    */
    private int id;

    /*
    Human-readable name of the relief center.
    Example: "Main Relief Center", "North Relief Hub"
    */
    private String name;

    /*
    X coordinate (latitude equivalent).
    Used for distance calculations.
    */
    private double x;

    /*
    Y coordinate (longitude equivalent).
    Used for distance calculations.
    */
    private double y;

    /*
    List of resources available at this center.
    Each resource has availability status.
    */
    private List<Resource> resources;


    public ReliefCenter() {}

    public ReliefCenter(int id, String name, double x, double y, List<Resource> resources) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.resources = resources;
    }


    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getX() { return x; }
    public double getY() { return y; }
    public List<Resource> getResources() { return resources; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setResources(List<Resource> resources) { this.resources = resources; }
}