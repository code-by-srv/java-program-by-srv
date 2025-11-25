package Enum.TrafficLight;

public enum TrafficLight {
    RED("Stop"),YELLOW("Ready"),GREEN("Go");  // declaration of enum.

    private final String action;

    TrafficLight(String action) {   // Constructor
        this.action = action;
    }
}
/*
 Means with help of enum we have restricted the assign value(in this case it is
 color)
 */