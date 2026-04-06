package io.algorithm.codes.models;

/*
IoTAlert Model

Represents data sent from IoT sensors.

Example:
Flood sensor detects dangerous water level.
*/
public class DisasterReliefIoTAlert {

    // Village where sensor is installed
    private int villageId;

    // Type of sensor
    // Example: flood, earthquake, fire
    private String sensorType;

    // Sensor value
    // Example: water level 5.2 meters
    private double value;

    // Alert level
    // Example: normal / warning / critical
    private String status;

    public int getVillageId() { return villageId; }
    public void setVillageId(int villageId) { this.villageId = villageId; }

    public String getSensorType() { return sensorType; }
    public void setSensorType(String sensorType) { this.sensorType = sensorType; }

    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}