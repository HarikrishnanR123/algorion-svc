package io.algorithm.codes.models;

import io.algorithm.codes.models.dto.DispatchLocation;
import io.algorithm.codes.models.dto.DispatchRouteNode;
import io.algorithm.codes.models.dto.DispatchUser;

import java.time.LocalDateTime;
import java.util.List;

/*
============================================================
DispatchNotification Model
============================================================

Purpose:
--------
Represents a stored dispatch notification.

This is the in-memory entity that stores all dispatch
information. In future, this can be converted to a JPA
entity with @Entity annotation for database persistence.

Status flow:
RECEIVED -> DISPATCHED -> DELIVERED
*/
public class DispatchNotification {

    private String notificationId;
    private int centerId;
    private String centerName;
    private DispatchLocation centerLocation;
    private Priority priority;
    private int totalPeople;
    private double totalDistance;
    private String etaLabel;
    private LocalDateTime requestedAt;
    private List<DispatchUser> users;
    private List<String> resources;
    private List<DispatchRouteNode> routeNodes;
    private String status;  // RECEIVED, DISPATCHED, DELIVERED
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public DispatchNotification() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters
    public String getNotificationId() { return notificationId; }
    public int getCenterId() { return centerId; }
    public String getCenterName() { return centerName; }
    public DispatchLocation getCenterLocation() { return centerLocation; }
    public Priority getPriority() { return priority; }
    public int getTotalPeople() { return totalPeople; }
    public double getTotalDistance() { return totalDistance; }
    public String getEtaLabel() { return etaLabel; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public List<DispatchUser> getUsers() { return users; }
    public List<String> getResources() { return resources; }
    public List<DispatchRouteNode> getRouteNodes() { return routeNodes; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    // Setters
    public void setNotificationId(String notificationId) { this.notificationId = notificationId; }
    public void setCenterId(int centerId) { this.centerId = centerId; }
    public void setCenterName(String centerName) { this.centerName = centerName; }
    public void setCenterLocation(DispatchLocation centerLocation) { this.centerLocation = centerLocation; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public void setTotalPeople(int totalPeople) { this.totalPeople = totalPeople; }
    public void setTotalDistance(double totalDistance) { this.totalDistance = totalDistance; }
    public void setEtaLabel(String etaLabel) { this.etaLabel = etaLabel; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    public void setUsers(List<DispatchUser> users) { this.users = users; }
    public void setResources(List<String> resources) { this.resources = resources; }
    public void setRouteNodes(List<DispatchRouteNode> routeNodes) { this.routeNodes = routeNodes; }
    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}