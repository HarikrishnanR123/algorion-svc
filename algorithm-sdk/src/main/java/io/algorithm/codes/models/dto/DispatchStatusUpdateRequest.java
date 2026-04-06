package io.algorithm.codes.models.dto;

/*
============================================================
DispatchStatusUpdateRequest DTO
============================================================

Purpose:
--------
Request payload for PUT /api/dispatch/notifications/{id}/status

Updates the status of a dispatch notification.

Valid status transitions:
RECEIVED -> DISPATCHED -> DELIVERED

Example Request:
{
    "status": "DISPATCHED"
}
*/
public class DispatchStatusUpdateRequest {

    private String status;

    public DispatchStatusUpdateRequest() {}

    public DispatchStatusUpdateRequest(String status) {
        this.status = status;
    }

    // Getter
    public String getStatus() { return status; }

    // Setter
    public void setStatus(String status) { this.status = status; }
}