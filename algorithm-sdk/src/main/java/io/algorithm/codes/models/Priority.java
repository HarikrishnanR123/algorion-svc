package io.algorithm.codes.models;

/*
============================================================
Priority Enum (Disaster Relief System)
============================================================

Purpose:
--------
Represents urgency levels for dispatch notifications.

Used to prioritize relief operations:
• HIGH - Critical emergencies, served first
• MEDIUM - Standard priority requests
• LOW - Non-urgent assistance

Sorting order: HIGH > MEDIUM > LOW
*/
public enum Priority {
    HIGH(1),
    MEDIUM(2),
    LOW(3);

    private final int order;

    Priority(int order) {
        this.order = order;
    }

    /*
    Returns sort order value.
    Lower value = higher priority.
    Used for sorting notifications.
    */
    public int getOrder() {
        return order;
    }

    /*
    Parse priority from string (case-insensitive).
    Defaults to MEDIUM if invalid.
    */
    public static Priority fromString(String value) {
        if (value == null) return MEDIUM;

        switch (value.toUpperCase().trim()) {
            case "HIGH":
                return HIGH;
            case "LOW":
                return LOW;
            case "MEDIUM":
            case "MED":
            default:
                return MEDIUM;
        }
    }
}