package io.algorithm.engine.controllers.service;

import io.algorithm.codes.models.Location;
import jakarta.inject.Singleton;

@Singleton
public class DisasterReliefNotificationService {

    /*
    Purpose:
    Simulate sending a notification to a village.

    In a real system this could send:
    - SMS
    - Mobile push notification
    - Radio alert
    - Emergency broadcast

    For this prototype we simply log it.
    */

    public void notifyVillage(Location village) {

        System.out.println(
                "Notification sent to village ID: " + village.getId()
                        + " | Location: (" + village.getX() + "," + village.getY() + ")"
        );
    }
}