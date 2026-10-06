package com.ticketbookingsystem.exceptions;

public class SeatUnavailableException extends Exception{

	private static final long serialVersionUID = 1L;

	public SeatUnavailableException(String s) {
		super(s);
	}
}
