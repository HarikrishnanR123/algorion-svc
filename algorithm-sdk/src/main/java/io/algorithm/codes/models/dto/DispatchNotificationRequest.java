package io.algorithm.codes.models.dto;

import java.time.LocalDateTime;
import java.util.List;

/*
============================================================
DispatchNotificationRequest DTO
============================================================

Purpose:
--------
Request payload for POST /api/dispatch/notify endpoint.

Called by frontend when user confirms a relief request.
Contains all information needed to dispatch relief to users.

Example Request:
{
    "centerId": 1,
    "centerName": "Main Relief Center",
    "centerLocation": { "x": 10.0, "y": 10.0 },
    "priority": "HIGH",
    "totalPeople": 12,
    "totalDistance": 8.4,
    "etaLabel": "~13 min",
    "requestedAt": "2026-03-29T10:45:00",
    "users": [...],
    "resources": ["Medical", "Water", "Food"],
    "routeNodes": [...]
}
*/
public class DispatchNotificationRequest {

    private int centerId;
    private String centerName;
    private DispatchLocation centerLocation;
    private String priority;
    private int totalPeople;
    private double totalDistance;
    private String etaLabel;
    private LocalDateTime requestedAt;
    private List<DispatchUser> users;
    private List<String> resources;
    private List<DispatchRouteNode> routeNodes;

    public DispatchNotificationRequest() {}

    // Getters
    public int getCenterId() { return centerId; }
    public String getCenterName() { return centerName; }
    public DispatchLocation getCenterLocation() { return centerLocation; }
    public String getPriority() { return priority; }
    public int getTotalPeople() { return totalPeople; }
    public double getTotalDistance() { return totalDistance; }
    public String getEtaLabel() { return etaLabel; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public List<DispatchUser> getUsers() { return users; }
    public List<String> getResources() { return resources; }
    public List<DispatchRouteNode> getRouteNodes() { return routeNodes; }

    // Setters
    public void setCenterId(int centerId) { this.centerId = centerId; }
    public void setCenterName(String centerName) { this.centerName = centerName; }
    public void setCenterLocation(DispatchLocation centerLocation) { this.centerLocation = centerLocation; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setTotalPeople(int totalPeople) { this.totalPeople = totalPeople; }
    public void setTotalDistance(double totalDistance) { this.totalDistance = totalDistance; }
    public void setEtaLabel(String etaLabel) { this.etaLabel = etaLabel; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    public void setUsers(List<DispatchUser> users) { this.users = users; }
    public void setResources(List<String> resources) { this.resources = resources; }
    public void setRouteNodes(List<DispatchRouteNode> routeNodes) { this.routeNodes = routeNodes; }
}