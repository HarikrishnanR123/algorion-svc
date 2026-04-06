package io.algorithm.engine.controllers.Controller;

import io.algorithm.codes.models.ReliefCenter;
import io.algorithm.codes.models.dto.EtaRequest;
import io.algorithm.codes.models.dto.EtaResponse;
import io.algorithm.codes.models.dto.UserAssignmentRequest;
import io.algorithm.codes.models.dto.UserAssignmentResponse;
import io.algorithm.engine.controllers.service.ReliefCenterService;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;

import java.util.List;

/*
============================================================
ReliefCenterController
============================================================

REST API endpoints for disaster relief center operations.

Endpoints:
----------

1. GET /api/relief-centers
   Returns all relief centers with their resources.
   Replaces hardcoded RELIEF_CENTERS[] from frontend.

2. POST /api/route/assign-users
   Assigns users to their nearest center.
   Used for Location Preview feature.

3. POST /api/route/eta
   Calculates estimated time of arrival.
   Replaces frontend ETA calculation.

Base Path: /api
*/
@Controller("/api")
public class ReliefCenterController {

    private final ReliefCenterService reliefCenterService;

    public ReliefCenterController(ReliefCenterService reliefCenterService) {
        this.reliefCenterService = reliefCenterService;
    }


    /*
    ============================================================
    GET /api/relief-centers
    ============================================================

    Returns all relief centers with their resources.

    Response:
    [
        {
            "id": 1,
            "name": "Main Relief Center",
            "x": 10.0, "y": 10.0,
            "resources": [
                { "key": "medical", "icon": "🚑", "label": "Medical", "available": true },
                { "key": "water", "icon": "💧", "label": "Water", "available": true },
                ...
            ]
        },
        ...
    ]

    Frontend should call this on app init and store in state.
    */
    @Get("/relief-centers")
    public List<ReliefCenter> getReliefCenters() {
        return reliefCenterService.getAllReliefCenters();
    }


    /*
    ============================================================
    POST /api/route/assign-users
    ============================================================

    Assigns each user to their nearest relief center.

    Request:
    {
        "centers": [ {id, x, y}, {id, x, y}, {id, x, y} ],
        "users": [ {id, x, y}, {id, x, y}, ... ]
    }

    Response:
    {
        "assignments": [
            { "userId": 1, "nearestCenterId": 1, "distance": 2.2 },
            ...
        ],
        "centerGroups": {
            "1": [1, 2],
            "2": [4],
            "3": [3]
        }
    }

    Used for Location Preview:
    - Draw colored lines from each user to assigned center
    - Each center gets a different color
    */
    @Post("/route/assign-users")
    public UserAssignmentResponse assignUsersToNearestCenters(@Body UserAssignmentRequest request) {
        return reliefCenterService.assignUsersToNearestCenters(request);
    }


    /*
    ============================================================
    POST /api/route/eta
    ============================================================

    Calculate estimated time of arrival based on route progress.

    Request:
    { "totalWeight": 20.5, "visitedWeight": 8.2 }

    Response:
    { "etaMinutes": 18, "label": "~18 min" }

    When arrived:
    { "etaMinutes": 0, "label": "Arrived" }

    The 1.5 multiplier (weight-to-minutes conversion) is
    a business rule centralized in backend.
    */
    @Post("/route/eta")
    public EtaResponse calculateEta(@Body EtaRequest request) {
        return reliefCenterService.calculateEta(request);
    }
}

/*
============================================================
Sample API Calls
============================================================

1. GET /api/relief-centers
   curl http://localhost:8080/api/relief-centers

2. POST /api/route/assign-users
   curl -X POST http://localhost:8080/api/route/assign-users \
     -H "Content-Type: application/json" \
     -d '{
       "centers": [
         { "id": 1, "x": 10.0, "y": 10.0 },
         { "id": 2, "x": 5.0, "y": 20.0 },
         { "id": 3, "x": 25.0, "y": 8.0 }
       ],
       "users": [
         { "id": 1, "x": 12.0, "y": 11.0 },
         { "id": 2, "x": 8.0, "y": 18.0 },
         { "id": 3, "x": 22.0, "y": 10.0 },
         { "id": 4, "x": 6.0, "y": 19.0 }
       ]
     }'

3. POST /api/route/eta
   curl -X POST http://localhost:8080/api/route/eta \
     -H "Content-Type: application/json" \
     -d '{ "totalWeight": 20.5, "visitedWeight": 8.2 }'

============================================================
*/