package com.eventpass.platform.model;

public class Event {
    private Long id;
    private String title;
    private double ticketPrice;
    private int totalSeats;
    private int availableSeats;

    public Event() {
    }

    public Event(Long id, String title, double ticketPrice, int totalSeats) {
        this.id = id;
        this.title = title;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
        // When an event is created, all seats are initially available
        this.availableSeats = totalSeats;
    }

    // Business Logic Method capitalizing on encapsulation
    public boolean bookSeats(int count) {
        if (count > 0 && this.availableSeats >= count) {
            this.availableSeats -= count;
            return true; // Booking successful
        }
        return false; // Not enough seats or invalid count
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    // Note: We intentionally omit a direct setter for availableSeats to protect data integrity!
}