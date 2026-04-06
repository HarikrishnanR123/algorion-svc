package io.algorithm.codes.models;

/*
============================================================
Resource Model (Disaster Relief System)
============================================================

Purpose:
--------
Represents a resource available at a relief center.

Resources can include:
• Medical supplies (ambulance, first aid)
• Water and food supplies
• Shelter materials
• Communication equipment

Each resource has availability status that helps
the system route users to centers with needed supplies.
*/
public class Resource {

    /*
    Unique key identifier for the resource type.
    Example: "medical", "water", "food", "shelter"
    */
    private String key;

    /*
    Icon representation for UI display.
    Example: "\uD83D\uDE91", "\uD83D\uDCA7", "\uD83C\uDF5E", "\uD83C\uDFE0"
    (ambulance, water drop, bread, house emojis)
    */
    private String icon;

    /*
    Human-readable label for the resource.
    Example: "Medical", "Water", "Food", "Shelter"
    */
    private String label;

    /*
    Availability status of this resource at the center.
    true = available for distribution
    false = depleted or unavailable
    */
    private boolean available;


    public Resource() {}

    public Resource(String key, String icon, String label, boolean available) {
        this.key = key;
        this.icon = icon;
        this.label = label;
        this.available = available;
    }


    // Getters
    public String getKey() { return key; }
    public String getIcon() { return icon; }
    public String getLabel() { return label; }
    public boolean isAvailable() { return available; }

    // Setters
    public void setKey(String key) { this.key = key; }
    public void setIcon(String icon) { this.icon = icon; }
    public void setLabel(String label) { this.label = label; }
    public void setAvailable(boolean available) { this.available = available; }
}