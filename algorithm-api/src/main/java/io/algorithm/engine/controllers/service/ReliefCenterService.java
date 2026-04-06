package io.algorithm.engine.controllers.service;

import io.algorithm.codes.models.Location;
import io.algorithm.codes.models.ReliefCenter;
import io.algorithm.codes.models.Resource;
import io.algorithm.codes.models.dto.EtaRequest;
import io.algorithm.codes.models.dto.EtaResponse;
import io.algorithm.codes.models.dto.UserAssignment;
import io.algorithm.codes.models.dto.UserAssignmentRequest;
import io.algorithm.codes.models.dto.UserAssignmentResponse;
import jakarta.inject.Singleton;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
============================================================
ReliefCenterService
============================================================

This service contains business logic for:

1. Getting all relief centers (replaces hardcoded frontend data)
2. Assigning users to nearest centers (Location Preview feature)
3. Calculating ETA based on route progress

These operations were previously hardcoded in Angular frontend:
• RELIEF_CENTERS[] in disaster-relief.service.ts
• distFromCenter() in setup-panel.component.ts
• estimatedEta getter in tracker-panel.component.ts
*/
@Singleton
public class ReliefCenterService {

    /*
    ============================================================
    BUSINESS CONFIGURATION
    ============================================================

    Weight-to-minutes conversion multiplier.
    This business rule was previously hardcoded in frontend.
    Can be externalized to application.yml if needed.
    */
    private static final double ETA_MULTIPLIER = 1.5;


    /*
    ============================================================
    GET ALL RELIEF CENTERS
    ============================================================

    Returns the list of all relief centers with their resources.

    This replaces the hardcoded RELIEF_CENTERS[] constant
    from disaster-relief.service.ts lines 45-85.

    In future iterations, this can be backed by a database.
    */
    public List<ReliefCenter> getAllReliefCenters() {

        List<ReliefCenter> centers = new ArrayList<>();

        // Main Relief Center
        centers.add(new ReliefCenter(
            1,
            "Main Relief Center",
            10.0,
            10.0,
            buildMainCenterResources()
        ));

        // North Relief Hub
        centers.add(new ReliefCenter(
            2,
            "North Relief Hub",
            5.0,
            20.0,
            buildNorthHubResources()
        ));

        // East Emergency Depot
        centers.add(new ReliefCenter(
            3,
            "East Emergency Depot",
            25.0,
            8.0,
            buildEastDepotResources()
        ));

        return centers;
    }


    /*
    ============================================================
    ASSIGN USERS TO NEAREST CENTERS
    ============================================================

    For each user, find the center with minimum Euclidean distance.

    This replaces distFromCenter() calculation from
    setup-panel.component.ts lines 55-59.

    Used for Location Preview feature:
    • Shows all centers simultaneously
    • Draws colored lines from each user to assigned center
    • Visualizes service area distribution

    Algorithm:
    1. For each user, calculate distance to all centers
    2. Find center with minimum distance
    3. Create assignment record
    4. Group users by their assigned center
    */
    public UserAssignmentResponse assignUsersToNearestCenters(UserAssignmentRequest request) {

        List<Location> centers = request.getCenters();
        List<Location> users = request.getUsers();

        List<UserAssignment> assignments = new ArrayList<>();
        Map<String, List<Integer>> centerGroups = new HashMap<>();

        // Initialize center groups
        for (Location center : centers) {
            centerGroups.put(String.valueOf(center.getId()), new ArrayList<>());
        }

        // Assign each user to nearest center
        for (Location user : users) {

            int nearestCenterId = -1;
            double minDistance = Double.MAX_VALUE;

            // Find nearest center
            for (Location center : centers) {
                double dist = euclideanDistance(user, center);

                if (dist < minDistance) {
                    minDistance = dist;
                    nearestCenterId = center.getId();
                }
            }

            // Create assignment
            UserAssignment assignment = new UserAssignment(
                user.getId(),
                nearestCenterId,
                Math.round(minDistance * 100.0) / 100.0  // Round to 2 decimal places
            );
            assignments.add(assignment);

            // Add to center group
            String centerKey = String.valueOf(nearestCenterId);
            if (centerGroups.containsKey(centerKey)) {
                centerGroups.get(centerKey).add(user.getId());
            }
        }

        return new UserAssignmentResponse(assignments, centerGroups);
    }


    /*
    ============================================================
    CALCULATE ETA
    ============================================================

    Calculate estimated time of arrival based on route progress.

    This replaces the estimatedEta getter from
    tracker-panel.component.ts lines 179-183.

    Formula:
    remaining = totalWeight - visitedWeight
    ETA = ceil(remaining * 1.5) minutes

    The 1.5 multiplier converts distance units to minutes.
    This business rule is now centralized in backend.
    */
    public EtaResponse calculateEta(EtaRequest request) {

        double remaining = request.getTotalWeight() - request.getVisitedWeight();

        // Handle completed route
        if (remaining <= 0) {
            return new EtaResponse(0, "Arrived");
        }

        int etaMinutes = (int) Math.ceil(remaining * ETA_MULTIPLIER);
        String label = "~" + etaMinutes + " min";

        return new EtaResponse(etaMinutes, label);
    }


    /*
    ============================================================
    EUCLIDEAN DISTANCE CALCULATION
    ============================================================

    Calculate distance between two locations using
    Euclidean formula: sqrt((x2-x1)² + (y2-y1)²)

    This can later be upgraded to real-world road distance
    using a routing API (Google Maps, OpenStreetMap, etc.)
    */
    private double euclideanDistance(Location a, Location b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }


    /*
    ============================================================
    RESOURCE BUILDERS
    ============================================================

    Build resource lists for each relief center.
    These match the data from disaster-relief.service.ts.

    In future iterations, resources can be stored in database
    and updated dynamically based on supply levels.
    */

    private List<Resource> buildMainCenterResources() {
        return Arrays.asList(
            new Resource("medical", "\uD83D\uDE91", "Medical", true),      // ambulance emoji
            new Resource("water", "\uD83D\uDCA7", "Water", true),          // water drop emoji
            new Resource("food", "\uD83C\uDF5E", "Food", true),            // bread emoji
            new Resource("shelter", "\uD83C\uDFE0", "Shelter", true)       // house emoji
        );
    }

    private List<Resource> buildNorthHubResources() {
        return Arrays.asList(
            new Resource("medical", "\uD83D\uDE91", "Medical", true),
            new Resource("water", "\uD83D\uDCA7", "Water", true),
            new Resource("food", "\uD83C\uDF5E", "Food", false),           // Not available
            new Resource("shelter", "\uD83C\uDFE0", "Shelter", true)
        );
    }

    private List<Resource> buildEastDepotResources() {
        return Arrays.asList(
            new Resource("medical", "\uD83D\uDE91", "Medical", false),     // Not available
            new Resource("water", "\uD83D\uDCA7", "Water", true),
            new Resource("food", "\uD83C\uDF5E", "Food", true),
            new Resource("shelter", "\uD83C\uDFE0", "Shelter", false)      // Not available
        );
    }
}