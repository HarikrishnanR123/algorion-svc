package io.algorithm.codes.models;

/*
============================================================
Location Model (Disaster Relief System)
============================================================

Purpose:
--------
Represents a geographic location involved in the disaster
relief operation.

A location can represent:

• Relief Center (supply warehouse)
• Affected Village
• Emergency medical camp
• Supply distribution point

Each location has coordinates (x, y) that allow the system
to calculate distances between locations.

These distances are used by the algorithms:

1️⃣ KNN → to find nearest villages requesting help
2️⃣ Prim's Algorithm → to build the minimum delivery route

Example real-world locations:

Relief Center → (10,10)

Villages requesting help:
Village A → (12,11)
Village B → (15,14)
Village C → (11,9)
Village D → (18,20)

The system uses these coordinates to calculate
travel distance between locations.
*/
public class Location {

    /*
    --------------------------------------------------------
    Unique Location Identifier
    --------------------------------------------------------

    Each location has a unique ID.

    This helps the system identify villages or
    relief centers when building delivery routes.

    Example:

    0 → Relief Center
    1 → Village A
    2 → Village B
    3 → Village C
    4 → Village D
    */
    private int id;



    /*
    --------------------------------------------------------
    X Coordinate (Latitude)
    --------------------------------------------------------

    Represents the horizontal position of the location.

    In real-world systems this could represent
    geographic latitude.

    Example:
    Relief Center → x = 10
    Village A → x = 12
    Village C → x = 11
    */
    private double x;



    /*
    --------------------------------------------------------
    Y Coordinate (Longitude)
    --------------------------------------------------------

    Represents the vertical position of the location.

    In real-world systems this could represent
    geographic longitude.

    Example:
    Relief Center → y = 10
    Village A → y = 11
    Village C → y = 9
    */
    private double y;



    /*
    Default constructor

    Required by frameworks (like Micronaut or Spring)
    to create objects when parsing JSON requests.
    */
    public Location() {}



    /*
    Parameterized constructor

    Used when creating a location manually in code.

    Example:

    new Location(1, 12, 11)
    → Village A
    */
    public Location(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }



    // Getter methods allow other classes to read values

    public int getId() {
        return id;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }



    // Setter methods allow values to be updated

    public void setId(int id) {
        this.id = id;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
}