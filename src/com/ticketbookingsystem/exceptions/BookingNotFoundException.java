package com.ticketbookingsystem.exceptions;

public class BookingNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;

	public BookingNotFoundException(String msg) {
		super(msg);
	}
}
