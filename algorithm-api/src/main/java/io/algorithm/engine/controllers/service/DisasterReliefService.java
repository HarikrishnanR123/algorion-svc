package io.algorithm.engine.controllers.service;

/*
============================================================
DisasterReliefService
============================================================

This class contains the core algorithm logic of the
Disaster Relief Coordination System.

The system helps relief centers distribute supplies
(food, water, medicine) to affected villages efficiently.

Real World Scenario
-------------------

During disasters (flood, earthquake, cyclone):

• Multiple villages send emergency help requests
• Relief centers have limited trucks and supplies
• Deliveries must be planned carefully

The system performs these steps:

1️⃣ Receive village help requests
2️⃣ Identify the nearest villages using KNN
3️⃣ Send notifications to those villages
4️⃣ Build the best delivery route using Prim's Algorithm
5️⃣ Return the optimized route plan

Goal:
Serve the nearest villages first and minimize travel distance.
*/

import io.algorithm.codes.models.Constants;
import io.algorithm.codes.models.DispatchNotification;
import io.algorithm.codes.models.Location;
import io.algorithm.codes.models.Priority;
import io.algorithm.codes.models.RouteRequest;
import io.algorithm.codes.models.dto.DispatchNotificationRequest;
import io.algorithm.codes.models.dto.DispatchNotificationResponse;
import io.algorithm.codes.models.dto.DispatchRouteUpdateRequest;
import io.algorithm.codes.models.dto.EdgeDTO;
import io.algorithm.codes.models.dto.MSTResponse;
import io.algorithm.codes.models.dto.NodeDTO;
import io.algorithm.codes.models.dto.RouteSummaryDTO;
import jakarta.inject.Singleton;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Singleton
public class DisasterReliefService {

    /*
    ============================================================
    IN-MEMORY STORAGE FOR DISPATCH NOTIFICATIONS
    ============================================================

    Stores dispatch notifications in memory.
    In production, replace with JPA/database persistence.

    Key: notificationId (UUID)
    Value: DispatchNotification object
    */
    private final Map<String, DispatchNotification> notificationStore = new ConcurrentHashMap<>();

    /*
    Valid status values for dispatch notifications.
    */
    private static final String STATUS_RECEIVED = "RECEIVED";
    private static final String STATUS_DISPATCHED = "DISPATCHED";
    private static final String STATUS_DELIVERED = "DELIVERED";

    /*
    Notification service used to inform villages
    that supplies are on the way.

    Example notification message:

    "Relief supplies are on the way.
     Please prepare volunteers for distribution."

    In real systems this could send:
    • SMS
    • Push notification
    • Emergency broadcast
    */
    private DisasterReliefNotificationService disasterReliefNotificationService;


    /*
    Constructor injection.

    The notification service is provided by the framework
    (Micronaut dependency injection).
    */
    DisasterReliefService(DisasterReliefNotificationService disasterReliefNotificationService) {
        this.disasterReliefNotificationService = disasterReliefNotificationService;
    }



    /*
    ============================================================
    DISTANCE CALCULATION
    ============================================================

    Purpose:
    Calculate distance between two locations.

    Each location has coordinates (x,y).

    Example:

    Relief Center → (10,10)
    Village A     → (12,11)

    We calculate distance using Euclidean formula.

        distance = √((x1-x2)^2 + (y1-y2)^2)

    Why distance matters?

    Because we want to deliver supplies to
    the closest villages first.
    */
    private double distance(Location a, Location b) {

        double dx = a.getX() - b.getX(); // horizontal difference
        double dy = a.getY() - b.getY(); // vertical difference

        return Math.sqrt(dx * dx + dy * dy);
    }



    /*
    ============================================================
    KNN STEP (Village Prioritization)
    ============================================================

    KNN = K Nearest Neighbors

    Purpose:
    Select the K closest villages to the relief center.

    Example situation:

    Villages requesting help:

    A (12,11)
    B (15,14)
    C (11,9)
    D (18,20)
    E (9,8)

    Relief center decides:

        k = 3

    Meaning:
    Only the 3 closest villages will receive supplies first.

    Remaining villages will be served in the next delivery cycle.
    */
    private List<Location> findNearest(Location source, List<Location> locations, String priority) {
      int k ;

      switch (priority.toUpperCase()) {
           case Constants.HIGH:
                k = 5;
                break;
          case Constants.MEDIUM:
                k = 3;
                break;
          case Constants.LOW:
                k = 2;
                break;
            default:
                k = 3;
      }
        /*
        Copy the original list.

        We do this so sorting does not modify
        the original request data.
        */
        List<Location> sortedLocations = new ArrayList<>(locations);



        /*
        Sort villages based on distance from relief center.
        */
        sortedLocations.sort(
                Comparator.comparingDouble(l -> distance(source, l))
        );



        /*
        Store selected nearest villages.
        */
        List<Location> nearest = new ArrayList<>();



        /*
        Pick the first K villages from sorted list.
        */
        for (int i = 0; i < Math.min(k, sortedLocations.size()); i++) {

            nearest.add(sortedLocations.get(i));
        }

        return nearest;
    }



    /*
    ============================================================
    BUILD GRAPH (Distance Network)
    ============================================================

    Purpose:
    Create a distance matrix between locations.

    Example matrix:

            R   A   C
        R   0   2   3
        A   2   0   2
        C   3   2   0

    Each value represents travel distance
    between two locations.

    This matrix is used by Prim's algorithm
    to find the best delivery route.
    */
    private double[][] buildGraph(List<Location> nodes) {

        int n = nodes.size();

        double[][] graph = new double[n][n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                graph[i][j] = distance(nodes.get(i), nodes.get(j));
            }
        }

        return graph;
    }



    /*
    ============================================================
    FIND MINIMUM KEY
    ============================================================

    Helper function used by Prim's algorithm.

    It finds the village that can be connected
    with the smallest travel cost.

    This ensures the delivery route
    remains as short as possible.
    */
    private int findMinKey(double[] key, boolean[] mstSet) {

        double min = Double.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < key.length; i++) {

            if (!mstSet[i] && key[i] < min) {

                min = key[i];
                minIndex = i;
            }
        }

        return minIndex;
    }






    /*
    ============================================================
    MAIN WORKFLOW METHOD
    ============================================================

    This method performs the complete disaster
    relief coordination process.

    Workflow:

    1️⃣ Receive village requests
    2️⃣ Select nearest villages (KNN)
    3️⃣ Send supply notifications
    4️⃣ Build optimized route (Prim)
    5️⃣ Return delivery route with full response

    Returns:
    MSTResponse containing nodes, edges with coordinates,
    and route summary for frontend visualization.
    */
    public MSTResponse buildOptimizedRoute(RouteRequest request) {

        /*
        Step 1
        Select nearest villages.
        */
        List<Location> nearest = findNearest(
            request.getSource(),
            request.getLocations(),
            request.getPriority()
        );



        /*
        Step 2
        Notify villages that supplies are coming.

        Example message:

        "Relief supplies are on the way.
         Estimated arrival: 40 minutes."
        */
        for (Location village : nearest) {
            disasterReliefNotificationService.notifyVillage(village);
        }



        /*
        Step 3
        Create node list including relief center
        and selected villages.
        */
        List<Location> locations = new ArrayList<>();
        locations.add(request.getSource());
        locations.addAll(nearest);



        /*
        Step 4
        Build node map for quick ID-to-NodeDTO lookup.
        Also create list of NodeDTOs for response.
        */
        Map<Integer, NodeDTO> nodeMap = new HashMap<>();
        List<NodeDTO> nodeDTOs = new ArrayList<>();

        for (Location loc : locations) {
            NodeDTO node = NodeDTO.from(loc);
            nodeMap.put(loc.getId(), node);
            nodeDTOs.add(node);
        }



        /*
        Step 5
        Build distance graph.
        */
        double[][] graph = buildGraph(locations);



        /*
        Step 6
        Run Prim's algorithm to get parent array.
        */
        int[] parent = primForParent(graph);



        /*
        Step 7
        Convert parent array to EdgeDTOs with embedded coordinates.
        Calculate total weight for summary.
        */
        List<EdgeDTO> edgeDTOs = new ArrayList<>();
        double totalWeight = 0;

        for (int i = 1; i < locations.size(); i++) {
            int parentIdx = parent[i];
            Location fromLoc = locations.get(parentIdx);
            Location toLoc = locations.get(i);
            double weight = distance(fromLoc, toLoc);

            edgeDTOs.add(new EdgeDTO(
                nodeMap.get(fromLoc.getId()),
                nodeMap.get(toLoc.getId()),
                weight
            ));

            totalWeight += weight;
        }



        /*
        Step 8
        Build route summary with statistics.
        */
        RouteSummaryDTO summary = new RouteSummaryDTO(
            totalWeight,
            nodeDTOs.size(),
            edgeDTOs.size(),
            request.getPriority().toUpperCase()
        );



        /*
        Step 9
        Return complete response for frontend.
        */
        return new MSTResponse(
            NodeDTO.from(request.getSource()),
            nodeDTOs,
            edgeDTOs,
            summary
        );
    }



    /*
    ============================================================
    PRIM'S ALGORITHM (Returns Parent Array)
    ============================================================

    Purpose:
    Run Prim's algorithm and return the parent array
    so we can build EdgeDTOs with coordinates.

    The parent array tells us which node connects
    to which in the MST.
    */
    private int[] primForParent(double[][] graph) {

        int V = graph.length;

        int[] parent = new int[V];
        double[] key = new double[V];
        boolean[] mstSet = new boolean[V];

        for (int i = 0; i < V; i++) {
            key[i] = Double.MAX_VALUE;
            mstSet[i] = false;
        }

        key[0] = 0;
        parent[0] = -1;

        for (int count = 0; count < V - 1; count++) {

            int u = findMinKey(key, mstSet);
            mstSet[u] = true;

            for (int v = 0; v < V; v++) {

                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        return parent;
    }



    /*
    ============================================================
    DISPATCH NOTIFICATION METHODS
    ============================================================

    These methods handle dispatch notification operations:
    1. Create new dispatch notification
    2. Get notifications for a center
    3. Update notification status
    */


    /*
    ============================================================
    CREATE DISPATCH NOTIFICATION
    ============================================================

    Purpose:
    Store a new dispatch notification when user confirms
    a relief request from the frontend.

    Called by: POST /api/dispatch/notify

    Returns:
    Response with generated notificationId and status.
    */
    public DispatchNotificationResponse createDispatchNotification(DispatchNotificationRequest request) {

        // Generate unique ID
        String notificationId = UUID.randomUUID().toString();

        // Create notification entity
        DispatchNotification notification = new DispatchNotification();
        notification.setNotificationId(notificationId);
        notification.setCenterId(request.getCenterId());
        notification.setCenterName(request.getCenterName());
        notification.setCenterLocation(request.getCenterLocation());
        notification.setPriority(Priority.fromString(request.getPriority()));
        notification.setTotalPeople(request.getTotalPeople());
        notification.setTotalDistance(request.getTotalDistance());
        notification.setEtaLabel(request.getEtaLabel());
        notification.setRequestedAt(request.getRequestedAt() != null
            ? request.getRequestedAt()
            : LocalDateTime.now());
        notification.setUsers(request.getUsers());
        notification.setResources(request.getResources());
        notification.setRouteNodes(request.getRouteNodes());
        notification.setStatus(STATUS_RECEIVED);

        // Store in memory
        notificationStore.put(notificationId, notification);

        // Log for debugging
        System.out.println("[DISPATCH] New notification created: " + notificationId
            + " for center: " + request.getCenterName()
            + " with " + request.getTotalPeople() + " people");

        return new DispatchNotificationResponse(
            notificationId,
            STATUS_RECEIVED,
            "Dispatch notification recorded."
        );
    }


    /*
    ============================================================
    GET NOTIFICATIONS FOR CENTER
    ============================================================

    Purpose:
    Retrieve all pending notifications for a specific relief center.

    Called by: GET /api/dispatch/notifications?centerId=1

    Sorting:
    1. Priority (HIGH first)
    2. Then by requestedAt (newest first)

    Returns:
    List of DispatchNotification objects for the center.
    */
    public List<DispatchNotification> getNotificationsForCenter(int centerId) {

        return notificationStore.values().stream()
            // Filter by center ID
            .filter(n -> n.getCenterId() == centerId)
            // Sort by priority (HIGH=1, MEDIUM=2, LOW=3), then by requestedAt desc
            .sorted((a, b) -> {
                // First compare by priority order
                int priorityCompare = Integer.compare(
                    a.getPriority().getOrder(),
                    b.getPriority().getOrder()
                );
                if (priorityCompare != 0) {
                    return priorityCompare;
                }
                // Then by requestedAt descending (newest first)
                return b.getRequestedAt().compareTo(a.getRequestedAt());
            })
            .collect(Collectors.toList());
    }


    /*
    ============================================================
    UPDATE NOTIFICATION STATUS
    ============================================================

    Purpose:
    Update the status of a dispatch notification.

    Called by: PUT /api/dispatch/notifications/{id}/status

    Valid transitions:
    RECEIVED -> DISPATCHED -> DELIVERED

    Returns:
    Updated DispatchNotification or null if not found.
    */
    public DispatchNotification updateNotificationStatus(String notificationId, String newStatus) {

        DispatchNotification notification = notificationStore.get(notificationId);

        if (notification == null) {
            return null;
        }

        // Validate status value
        String normalizedStatus = newStatus.toUpperCase().trim();
        if (!isValidStatus(normalizedStatus)) {
            throw new IllegalArgumentException(
                "Invalid status: " + newStatus + ". Valid values: RECEIVED, DISPATCHED, DELIVERED"
            );
        }

        // Update status
        notification.setStatus(normalizedStatus);

        // Log for debugging
        System.out.println("[DISPATCH] Notification " + notificationId
            + " status updated to: " + normalizedStatus);

        return notification;
    }


    /*
    ============================================================
    GET NOTIFICATION BY ID
    ============================================================

    Purpose:
    Retrieve a single notification by its ID.

    Returns:
    DispatchNotification or null if not found.
    */
    public DispatchNotification getNotificationById(String notificationId) {
        return notificationStore.get(notificationId);
    }


    /*
    ============================================================
    GET ALL NOTIFICATIONS
    ============================================================

    Purpose:
    Retrieve all notifications (for admin/dashboard).

    Returns:
    List of all DispatchNotification objects.
    */
    public List<DispatchNotification> getAllNotifications() {
        return new ArrayList<>(notificationStore.values());
    }


    /*
    Helper method to validate status values.
    */
    private boolean isValidStatus(String status) {
        return STATUS_RECEIVED.equals(status)
            || STATUS_DISPATCHED.equals(status)
            || STATUS_DELIVERED.equals(status);
    }


    /*
    ============================================================
    UPDATE NOTIFICATION ROUTE DATA (PATCH)
    ============================================================

    Purpose:
    Update the notification record with actual computed route data
    after route + ETA are calculated post-confirmation.

    Called by: PATCH /api/dispatch/notifications/{id}

    When called:
    After route + ETA are computed post-confirmation
    (triggered by _activateDispatch() -> fetchRoute() -> fetchEta())

    Why needed:
    Without this, dispatch history shows:
    - totalDistance: 0
    - etaLabel: "—"

    This PATCH updates those fields with real computed values.

    Returns:
    Updated DispatchNotification or null if not found.
    */
    public DispatchNotification updateNotificationRouteData(
            String notificationId,
            DispatchRouteUpdateRequest request) {

        DispatchNotification notification = notificationStore.get(notificationId);

        if (notification == null) {
            return null;
        }

        // Update only the fields that are provided (partial update)
        if (request.getTotalDistance() != null) {
            notification.setTotalDistance(request.getTotalDistance());
        }

        if (request.getEtaLabel() != null) {
            notification.setEtaLabel(request.getEtaLabel());
        }

        if (request.getRouteNodes() != null) {
            notification.setRouteNodes(request.getRouteNodes());
        }

        // Update timestamp
        notification.setUpdatedAt(LocalDateTime.now());

        // Log for debugging
        System.out.println("[DISPATCH] Notification " + notificationId
            + " route data updated: distance=" + notification.getTotalDistance()
            + ", eta=" + notification.getEtaLabel()
            + ", nodes=" + (notification.getRouteNodes() != null ? notification.getRouteNodes().size() : 0));

        return notification;
    }
}