package io.algorithm.codes.models.dto;

import io.algorithm.codes.models.Location;
import java.util.List;

/*
============================================================
UserAssignmentRequest DTO
============================================================

Purpose:
--------
Request payload for POST /api/route/assign-users endpoint.

This endpoint assigns each user to their nearest relief center
using Euclidean distance calculation.

Used in Location Preview feature:
• Shows all relief centers simultaneously
• Draws colored lines from each user to their assigned center
• Visualizes which users would be served by which center

Example Request:
{
    "centers": [
        { "id": 1, "x": 10.0, "y": 10.0 },
        { "id": 2, "x": 5.0, "y": 20.0 },
        { "id": 3, "x": 25.0, "y": 8.0 }
    ],
    "users": [
        { "id": 1, "x": 12.0, "y": 11.0 },
        { "id": 2, "x": 8.0, "y": 18.0 },
        { "id": 3, "x": 22.0, "y": 10.0 }
    ]
}
*/
public class UserAssignmentRequest {

    /*
    List of relief centers to consider for assignment.
    Each center has id, x, y coordinates.
    */
    private List<Location> centers;

    /*
    List of users/villages to assign to centers.
    Each user has id, x, y coordinates.
    */
    private List<Location> users;


    public UserAssignmentRequest() {}

    public UserAssignmentRequest(List<Location> centers, List<Location> users) {
        this.centers = centers;
        this.users = users;
    }


    // Getters
    public List<Location> getCenters() { return centers; }
    public List<Location> getUsers() { return users; }

    // Setters
    public void setCenters(List<Location> centers) { this.centers = centers; }
    public void setUsers(List<Location> users) { this.users = users; }
}