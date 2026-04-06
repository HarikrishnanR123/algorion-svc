package io.algorithm.codes.models.dto;

import java.util.List;
import java.util.Map;

/*
============================================================
UserAssignmentResponse DTO
============================================================

Purpose:
--------
Response payload for POST /api/route/assign-users endpoint.

Contains:
• Individual assignments (user → center with distance)
• Grouped assignments (center → list of user IDs)

Frontend uses this to:
• Draw colored lines from each user to their assigned center
• Group users visually by their serving center
• Each center gets a different color in the SVG

Example Response:
{
    "assignments": [
        { "userId": 1, "nearestCenterId": 1, "distance": 2.2 },
        { "userId": 2, "nearestCenterId": 1, "distance": 6.4 },
        { "userId": 3, "nearestCenterId": 3, "distance": 4.1 },
        { "userId": 4, "nearestCenterId": 2, "distance": 7.8 }
    ],
    "centerGroups": {
        "1": [1, 2],
        "2": [4],
        "3": [3]
    }
}
*/
public class UserAssignmentResponse {

    /*
    List of individual user assignments.
    Each assignment contains userId, nearestCenterId, and distance.
    */
    private List<UserAssignment> assignments;

    /*
    Map of center ID to list of user IDs served by that center.
    Key: center ID as string
    Value: list of user IDs assigned to that center
    */
    private Map<String, List<Integer>> centerGroups;


    public UserAssignmentResponse() {}

    public UserAssignmentResponse(List<UserAssignment> assignments, Map<String, List<Integer>> centerGroups) {
        this.assignments = assignments;
        this.centerGroups = centerGroups;
    }


    // Getters
    public List<UserAssignment> getAssignments() { return assignments; }
    public Map<String, List<Integer>> getCenterGroups() { return centerGroups; }

    // Setters
    public void setAssignments(List<UserAssignment> assignments) { this.assignments = assignments; }
    public void setCenterGroups(Map<String, List<Integer>> centerGroups) { this.centerGroups = centerGroups; }
}