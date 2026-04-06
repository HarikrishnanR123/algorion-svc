package io.algorithm.codes.models.dto;

/*
============================================================
DispatchNotificationResponse DTO
============================================================

Purpose:
--------
Response payload for POST /api/dispatch/notify endpoint.

Confirms that the dispatch notification was recorded.

Example Response:
{
    "notificationId": "uuid-here",
    "status": "RECEIVED",
    "message": "Dispatch notification recorded."
}
*/
public class DispatchNotificationResponse {

    private String notificationId;
    private String status;
    private String message;

    public DispatchNotificationResponse() {}

    public DispatchNotificationResponse(String notificationId, String status, String message) {
        this.notificationId = notificationId;
        this.status = status;
        this.message = message;
    }

    // Getters
    public String getNotificationId() { return notificationId; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }

    // Setters
    public void setNotificationId(String notificationId) { this.notificationId = notificationId; }
    public void setStatus(String status) { this.status = status; }
    public void setMessage(String message) { this.message = message; }
}