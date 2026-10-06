
package com.ticketbookingsystem;


public class Ticket  {

    private static final long serialVersionUID = 1L;

    private int ticketId;
    private int eventId;
    private int customerId;
    private int seatNumber;
    private double price;
    private TicketStatus status;

    public Ticket(int ticketId, int eventId, int customerId,
                  int seatNumber, double price) {

        this.ticketId = ticketId;
        this.eventId = eventId;
        this.customerId = customerId;
        this.seatNumber = seatNumber;
        this.price = price;
        this.status = TicketStatus.BOOKED;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId +
                ", Event ID: " + eventId +
                ", Customer ID: " + customerId +
                ", Seat: " + seatNumber +
                ", Price: " + price +
                ", Status: " + status;
    }
}
