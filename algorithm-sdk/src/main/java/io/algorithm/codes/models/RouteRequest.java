package io.algorithm.codes.models;

import java.util.List;

/*
============================================================
RouteRequest Model (Disaster Relief System)
============================================================

Purpose:
--------
This model represents the emergency request sent to the
backend disaster coordination system.

During a disaster (flood, earthquake, cyclone etc):

1. Villages send help requests
2. The system receives village locations
3. The system identifies the nearest villages
4. The system plans a supply delivery route

This object carries all required data for that process.

The backend will use this request to:

1️⃣ Identify nearest villages using KNN algorithm
2️⃣ Notify selected villages that supplies are coming
3️⃣ Build the minimum delivery route using Prim's Algorithm

Example real-world scenario:
----------------------------

Relief Center → (10,10)

Villages requesting help:

Village A → (12,11)
Village B → (15,14)
Village C → (11,9)
Village D → (18,20)

k = 3

Meaning:
System will select the 3 nearest villages first and plan
a delivery route for them.

*/
public class RouteRequest {

    /*
    --------------------------------------------------------
    Source Location (Relief Center)
    --------------------------------------------------------

    Represents the starting point of the delivery operation.

    In this disaster system the source is usually:

    - Relief center
    - Emergency warehouse
    - Disaster supply hub
    - Military support base

    Example:
    Relief Center → (10,10)

    All delivery trucks start from this location.
    */
    private Location source;



    /*
    --------------------------------------------------------
    Village Locations (Help Requests)
    --------------------------------------------------------

    This list contains all villages that requested help.

    Each Location object represents one village
    with its coordinates.

    Example list:

    Village A → (12,11)
    Village B → (15,14)
    Village C → (11,9)
    Village D → (18,20)

    These villages may have requested:

    - food
    - water
    - medicine
    - emergency supplies

    The system will analyze these locations
    to determine which villages should receive
    supplies first.
    */
    private List<Location> locations;



    /*
    --------------------------------------------------------
    K Value (Number of Villages to Serve First)
    --------------------------------------------------------

    k determines how many nearest villages should be served
    in the current delivery cycle.

    Example:

    k = 3
    K value taken baesd on dynmaically by condition based on Suer Ui slects Hig ,medium or low priority if hing k= 5,else k= 2 like wise we code form UI peiroty secides k value

    Meaning:
    Select the 3 closest villages to the relief center.

    Why this is needed:

    During disasters:
    - trucks are limited
    - fuel is limited
    - supplies are limited

    So the system prioritizes the nearest villages first.

    Remaining villages will be served in the next delivery cycle.
    */
    String priority;




    // Getter methods allow the backend service to read values

    public Location getSource() {
        return source;
    }

    public List<Location> getLocations() {
        return locations;
    }

    public String getPriority() {
        return priority;
    }




    // Setter methods allow the controller to populate this object
    // when a request is received from the client

    public void setSource(Location source) {
        this.source = source;
    }

    public void setLocations(List<Location> locations) {
        this.locations = locations;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}