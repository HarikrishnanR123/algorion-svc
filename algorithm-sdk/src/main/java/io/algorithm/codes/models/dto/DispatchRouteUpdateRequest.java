package io.algorithm.codes.models.dto;

import java.util.List;

/*
============================================================
DispatchRouteUpdateRequest DTO
============================================================

Purpose:
--------
Request payload for PATCH /api/dispatch/notifications/{id}

Updates the notification record with actual computed route data
after route + ETA are calculated post-confirmation.

Called by:
Frontend's _activateDispatch() -> fetchRoute() -> fetchEta()

Example Request:
{
    "totalDistance": 7.89,
    "etaLabel": "~6 min",
    "routeNodes": [
        { "id": 0, "x": 10.0, "y": 10.0 },
        { "id": 3, "x": 11.0, "y": 9.0  },
        { "id": 1, "x": 12.0, "y": 11.0 },
        { "id": 2, "x": 15.0, "y": 14.0 }
    ]
}

Why this endpoint is needed:
----------------------------
Without it, dispatch history shows:
- totalDistance: 0
- etaLabel: "—"

This PATCH updates those fields with real computed values.
*/
public class DispatchRouteUpdateRequest {

    private Double totalDistance;
    private String etaLabel;
    private List<DispatchRouteNode> routeNodes;

    public DispatchRouteUpdateRequest() {}

    public DispatchRouteUpdateRequest(Double totalDistance, String etaLabel, List<DispatchRouteNode> routeNodes) {
        this.totalDistance = totalDistance;
        this.etaLabel = etaLabel;
        this.routeNodes = routeNodes;
    }

    // Getters
    public Double getTotalDistance() { return totalDistance; }
    public String getEtaLabel() { return etaLabel; }
    public List<DispatchRouteNode> getRouteNodes() { return routeNodes; }

    // Setters
    public void setTotalDistance(Double totalDistance) { this.totalDistance = totalDistance; }
    public void setEtaLabel(String etaLabel) { this.etaLabel = etaLabel; }
    public void setRouteNodes(List<DispatchRouteNode> routeNodes) { this.routeNodes = routeNodes; }
}