package com.ticketbookingsystem.exceptions;

public class EventAlreadyExistsException extends Exception{
	private static final long serialVersionUID = 1L;

	public EventAlreadyExistsException(String s) {
		super(s);
	}
}
