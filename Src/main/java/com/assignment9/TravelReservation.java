package com.assignment9;

import java.util.ArrayList;

public class TravelReservation {

    private ArrayList<String> flights = new ArrayList<>();
    private ArrayList<String> hotels = new ArrayList<>();
    private ArrayList<String> reservations = new ArrayList<>();

    public TravelReservation() {
        flights.add("Austin to Dallas");
        flights.add("Austin to Houston");
        flights.add("Austin to Chicago");

        hotels.add("Marriott");
        hotels.add("Hilton");
        hotels.add("Hyatt");
    }

    public void searchFlights(String destination) {
        for (String flight : flights) {
            if (flight.contains(destination)) {
                System.out.println("Flight Found: " + flight);
            }
        }
    }

    public void searchHotels(String hotelName) {
        for (String hotel : hotels) {
            if (hotel.contains(hotelName)) {
                System.out.println("Hotel Found: " + hotel);
            }
        }
    }

    public void bookReservation(String reservation) {
        if (flights.contains(reservation) || hotels.contains(reservation)) {
            reservations.add(reservation);
            System.out.println("Booking Successful: " + reservation);
        } else {
            System.out.println("Reservation Not Available");
        }
    }

    public void cancelReservation(String reservation) {
        if (reservations.remove(reservation)) {
            System.out.println("Booking Cancelled: " + reservation);
        } else {
            System.out.println("Reservation Not Found");
        }
    }

    public void displayReservations() {
        System.out.println("Reservations: " + reservations);
    }

    public static void main(String[] args) {

        TravelReservation travel = new TravelReservation();

        System.out.println("Search Flights:");
        travel.searchFlights("Dallas");

        System.out.println("\nSearch Hotels:");
        travel.searchHotels("Hilton");

        System.out.println("\nBooking Reservations:");
        travel.bookReservation("Austin to Dallas");
        travel.bookReservation("Hilton");

        travel.displayReservations();

        System.out.println("\nCancel Reservation:");
        travel.cancelReservation("Hilton");

        travel.displayReservations();
    }
}