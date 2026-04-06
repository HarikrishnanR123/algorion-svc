package io.algorithm.codes.models;

/*
 Edge Model

 Purpose:
 Represents a connection between two locations.

 After running Prim's algorithm, we get a set of edges
 that connect locations with minimum total distance.

 Each edge tells the UI:
 "draw a route from location A to location B"

 Example:
 from = 0
 to = 1

 Meaning:
 location 0 is connected to location 1
*/
public class Edge {

    // starting node of the connection
    private int from;

    // destination node of the connection
    private int to;

    public Edge(int from, int to) {
        this.from = from;
        this.to = to;
    }

    public int getFrom() { return from; }

    public int getTo() { return to; }
}
