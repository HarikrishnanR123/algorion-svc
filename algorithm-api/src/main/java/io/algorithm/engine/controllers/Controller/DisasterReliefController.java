package io.algorithm.engine.controllers.Controller;

import io.algorithm.codes.models.DispatchNotification;
import io.algorithm.codes.models.RouteRequest;
import io.algorithm.codes.models.dto.DispatchNotificationRequest;
import io.algorithm.codes.models.dto.DispatchNotificationResponse;
import io.algorithm.codes.models.dto.DispatchRouteUpdateRequest;
import io.algorithm.codes.models.dto.DispatchStatusUpdateRequest;
import io.algorithm.codes.models.dto.MSTResponse;
import io.algorithm.engine.controllers.service.DisasterReliefService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Patch;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.annotation.QueryValue;

import java.util.List;

@Controller
public class DisasterReliefController {
    private DisasterReliefService disasterReliefService;

    DisasterReliefController(DisasterReliefService disasterReliefService) {
        this.disasterReliefService = disasterReliefService;
    }

    /*
    ============================================================
    POST /route/optimize (existing endpoint)
    ============================================================
    */
    @Post("/route/optimize")
    public MSTResponse optimizeRoute(@Body RouteRequest request) {
        return disasterReliefService.buildOptimizedRoute(request);
    }


    /*
    ============================================================
    DISPATCH NOTIFICATION ENDPOINTS
    ============================================================

    These endpoints handle dispatch notification operations
    for the disaster relief system.
    */


    /*
    ============================================================
    POST /api/dispatch/notify
    ============================================================

    Purpose:
    Record a new dispatch notification when user confirms
    a relief request from the frontend.

    Called after user clicks "Confirm Dispatch" button.
    */
    @Post("/api/dispatch/notify")
    public DispatchNotificationResponse createDispatchNotification(
            @Body DispatchNotificationRequest request) {
        return disasterReliefService.createDispatchNotification(request);
    }


    /*
    ============================================================
    GET /api/dispatch/notifications?centerId=1
    ============================================================

    Purpose:
    Get all pending notifications for a specific relief center.

    Sorted by:
    1. Priority (HIGH first)
    2. RequestedAt (newest first)
    */
    @Get("/api/dispatch/notifications")
    public List<DispatchNotification> getNotificationsForCenter(
            @QueryValue int centerId) {
        return disasterReliefService.getNotificationsForCenter(centerId);
    }


    /*
    ============================================================
    GET /api/dispatch/notifications/all
    ============================================================

    Purpose:
    Get all notifications across all centers (admin view).
    */
    @Get("/api/dispatch/notifications/all")
    public List<DispatchNotification> getAllNotifications() {
        return disasterReliefService.getAllNotifications();
    }


    /*
    ============================================================
    GET /api/dispatch/notifications/{notificationId}
    ============================================================

    Purpose:
    Get a specific notification by its ID.
    */
    @Get("/api/dispatch/notifications/{notificationId}")
    public HttpResponse<DispatchNotification> getNotificationById(
            @PathVariable String notificationId) {
        DispatchNotification notification = disasterReliefService.getNotificationById(notificationId);
        if (notification == null) {
            return HttpResponse.notFound();
        }
        return HttpResponse.ok(notification);
    }


    /*
    ============================================================
    PUT /api/dispatch/notifications/{notificationId}/status
    ============================================================

    Purpose:
    Update the status of a dispatch notification.

    Valid status transitions:
    RECEIVED -> DISPATCHED -> DELIVERED
    */
    @Put("/api/dispatch/notifications/{notificationId}/status")
    public HttpResponse<DispatchNotification> updateNotificationStatus(
            @PathVariable String notificationId,
            @Body DispatchStatusUpdateRequest request) {
        try {
            DispatchNotification notification = disasterReliefService.updateNotificationStatus(
                notificationId,
                request.getStatus()
            );
            if (notification == null) {
                return HttpResponse.notFound();
            }
            return HttpResponse.ok(notification);
        } catch (IllegalArgumentException e) {
            return HttpResponse.badRequest();
        }
    }


    /*
    ============================================================
    PATCH /api/dispatch/notifications/{notificationId}
    ============================================================

    Purpose:
    Update the notification record with actual computed route data
    after route + ETA are calculated post-confirmation.

    When called:
    After route + ETA are computed post-confirmation
    (triggered by _activateDispatch() -> fetchRoute() -> fetchEta())

    Why needed:
    Without this endpoint, dispatch history shows:
    - totalDistance: 0
    - etaLabel: "—"

    This PATCH updates those fields with real computed values.

    Request body (partial update - only fields being updated):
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

    Response: 200 OK with updated DispatchNotification
    */
    @Patch("/api/dispatch/notifications/{notificationId}")
    public HttpResponse<DispatchNotification> updateNotificationRouteData(
            @PathVariable String notificationId,
            @Body DispatchRouteUpdateRequest request) {

        DispatchNotification notification = disasterReliefService.updateNotificationRouteData(
            notificationId,
            request
        );

        if (notification == null) {
            return HttpResponse.notFound();
        }

        return HttpResponse.ok(notification);
    }

}

/*
============================================================
Sample Request Payload:
============================================================
{
    "source": { "id": 0, "x": 10.0, "y": 10.0 },
    "locations": [
        { "id": 1, "x": 12.0, "y": 11.0 },
        { "id": 2, "x": 15.0, "y": 14.0 },
        { "id": 3, "x": 11.0, "y": 9.0 },
        { "id": 4, "x": 18.0, "y": 20.0 }
    ],
    "priority": "High"
}

============================================================
Sample Response (MSTResponse):
============================================================
{
    "source": { "id": 0, "x": 10.0, "y": 10.0 },
    "nodes": [
        { "id": 0, "x": 10.0, "y": 10.0 },
        { "id": 3, "x": 11.0, "y": 9.0 },
        { "id": 1, "x": 12.0, "y": 11.0 },
        { "id": 2, "x": 15.0, "y": 14.0 },
        { "id": 4, "x": 18.0, "y": 20.0 }
    ],
    "edges": [
        {
            "from": { "id": 0, "x": 10.0, "y": 10.0 },
            "to": { "id": 3, "x": 11.0, "y": 9.0 },
            "weight": 1.41
        },
        {
            "from": { "id": 0, "x": 10.0, "y": 10.0 },
            "to": { "id": 1, "x": 12.0, "y": 11.0 },
            "weight": 2.24
        },
        {
            "from": { "id": 1, "x": 12.0, "y": 11.0 },
            "to": { "id": 2, "x": 15.0, "y": 14.0 },
            "weight": 4.24
        },
        {
            "from": { "id": 2, "x": 15.0, "y": 14.0 },
            "to": { "id": 4, "x": 18.0, "y": 20.0 },
            "weight": 6.71
        }
    ],
    "summary": {
        "totalWeight": 14.6,
        "nodeCount": 5,
        "edgeCount": 4,
        "priority": "HIGH"
    }
}

============================================================
Field Descriptions (Request):
============================================================
| Field     | Type           | Description                                              |
|-----------|----------------|----------------------------------------------------------|
| source    | Location       | Relief center / starting point                           |
| locations | List<Location> | Villages requesting help                                 |
| priority  | String         | "high", "medium", or "low" - determines k value for KNN  |

============================================================
Field Descriptions (Response):
============================================================
| Field   | Type             | Description                                           |
|---------|------------------|-------------------------------------------------------|
| source  | NodeDTO          | Relief center (for UI highlighting)                   |
| nodes   | List<NodeDTO>    | All locations in the optimized route                  |
| edges   | List<EdgeDTO>    | Connections with embedded coordinates for rendering   |
| summary | RouteSummaryDTO  | Route statistics (total distance, counts, priority)   |
*/
