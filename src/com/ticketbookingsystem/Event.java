package com.ticketbookingsystem;

public class Event {

	
	public Event(int eventId, String eventName, String category, String venue, String date, int totalSeats,
			int ticketPrice) {
		super();
		this.eventId = eventId;
		this.eventName = eventName;
		this.category = category;
		this.venue = venue;
		this.date = date;
		this.totalSeats = totalSeats;
		this.ticketPrice = ticketPrice;
		this.availableSeats=totalSeats;
	}
	
	private int eventId;
	private String eventName;
	private String category;
	private String venue;
	private String date;
	private int totalSeats;
	private int availableSeats;
	private int ticketPrice;
	
	public int getEventId() {
		return eventId;
	}
	public void setEventId(int eventId) {
		this.eventId = eventId;
	}
	public String getEventName() {
		return eventName;
	}
	public void setEventName(String eventName) {
		this.eventName = eventName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getVenue() {
		return venue;
	}
	public void setVenue(String venue) {
		this.venue = venue;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public int getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(int ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	
	@Override
	public String toString() {
		return "Event [eventId=" + eventId + ", eventName=" + eventName + ", category=" + category + ", venue=" + venue
				+ ", date=" + date + ", totalSeats=" + totalSeats + ", availableSeats=" + availableSeats
				+ ", ticketPrice=" + ticketPrice + "]";
	}

	
}
