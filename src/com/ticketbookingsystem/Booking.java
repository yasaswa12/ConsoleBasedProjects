package com.ticketbookingsystem;

import java.time.LocalDateTime;
import java.util.List;

public class Booking {
	public Booking(int bookingId, Customer customer, Event event, List<Ticket> tickets, double totalAmount) {
		super();
		this.bookingId = bookingId;
		this.customer = customer;
		this.event = event;
		this.tickets = tickets;
		this.totalAmount = totalAmount;
		this.bookingDate=LocalDateTime.now();
		this.status=BookingStatus.CONFIRMED;
	}

	private int bookingId;
	private Customer customer; 
	private Event event; 
	private List<Ticket> tickets; 
	private double totalAmount; 
	private LocalDateTime bookingDate; 
	private BookingStatus status;
	public int getBookingId() {
		return bookingId;
	}
	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Event getEvent() {
		return event;
	}
	public void setEvent(Event event) {
		this.event = event;
	}
	public List<Ticket> getTickets() {
		return tickets;
	}
	public void setTickets(List<Ticket> tickets) {
		this.tickets = tickets;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public LocalDateTime getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}
	public BookingStatus getStatus() {
		return status;
	}
	public void setStatus(BookingStatus status) {
		this.status = status;
	}
	
		
}
