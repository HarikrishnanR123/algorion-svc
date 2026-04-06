package io.algorithm.codes.models.dto;

/*
============================================================
DispatchUser DTO
============================================================

Purpose:
--------
Represents a user/village in a dispatch notification.

Contains:
• User identification (id, name)
• Location coordinates (x, y)
• Priority level for this user's request
• Number of people needing assistance
*/
public class DispatchUser {

    private int id;
    private String name;
    private double x;
    private double y;
    private String priority;
    private int people;

    public DispatchUser() {}

    public DispatchUser(int id, String name, double x, double y, String priority, int people) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.priority = priority;
        this.people = people;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getX() { return x; }
    public double getY() { return y; }
    public String getPriority() { return priority; }
    public int getPeople() { return people; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setPeople(int people) { this.people = people; }
}