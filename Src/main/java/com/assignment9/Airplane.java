package com.assignment9;

import java.time.LocalTime;

public class Airplane {

    private String flightNumber;
    private String destination;
    private LocalTime departureTime;
    private int delayTime;

    public Airplane(String flightNumber, String destination,
                    LocalTime departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.delayTime = 0;
    }

    public void delayFlight(int minutes) {
        delayTime = minutes;
    }

    public void checkFlightStatus() {
        if (delayTime > 0) {
            System.out.println("Flight Status: Delayed");
            System.out.println("Delay: " + delayTime + " minutes");
            System.out.println("New Departure Time: " +
                    departureTime.plusMinutes(delayTime));
        } else {
            System.out.println("Flight Status: On Time");
        }
    }

    public void displayFlight() {
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
        checkFlightStatus();
    }

    public static void main(String[] args) {

        Airplane flight = new Airplane("AI101", "Hyderabad",
                LocalTime.of(10, 30));

        System.out.println("Flight Details:");
        flight.displayFlight();

        flight.delayFlight(45);

        System.out.println("\nAfter Flight Delay:");
        flight.displayFlight();
    }
}