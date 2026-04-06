package io.algorithm.codes.models.dto;

/*
============================================================
UserAssignment DTO
============================================================

Purpose:
--------
Represents a single user's assignment to their nearest center.

Contains:
• User ID
• Assigned center ID
• Distance to that center

Used in UserAssignmentResponse.assignments list.

Example:
{
    "userId": 1,
    "nearestCenterId": 1,
    "distance": 2.2
}
*/
public class UserAssignment {

    /*
    ID of the user/village being assigned.
    */
    private int userId;

    /*
    ID of the relief center this user is assigned to.
    This is the center with minimum Euclidean distance.
    */
    private int nearestCenterId;

    /*
    Euclidean distance from user to their assigned center.
    Calculated as: sqrt((x2-x1)² + (y2-y1)²)
    */
    private double distance;


    public UserAssignment() {}

    public UserAssignment(int userId, int nearestCenterId, double distance) {
        this.userId = userId;
        this.nearestCenterId = nearestCenterId;
        this.distance = distance;
    }


    // Getters
    public int getUserId() { return userId; }
    public int getNearestCenterId() { return nearestCenterId; }
    public double getDistance() { return distance; }

    // Setters
    public void setUserId(int userId) { this.userId = userId; }
    public void setNearestCenterId(int nearestCenterId) { this.nearestCenterId = nearestCenterId; }
    public void setDistance(double distance) { this.distance = distance; }
}