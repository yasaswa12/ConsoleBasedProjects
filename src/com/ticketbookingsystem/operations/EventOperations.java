package com.ticketbookingsystem.operations;

import java.util.List;

import com.ticketbookingsystem.Event;
import com.ticketbookingsystem.exceptions.EventAlreadyExistsException;
import com.ticketbookingsystem.exceptions.EventNotFoundException;

public interface EventOperations {
	
	public abstract Event addEvent(Event e) throws EventAlreadyExistsException;
	
	 List<Event> viewEvents();
	 
	 Event searchEventById(int eid) throws EventNotFoundException;
	 
	 void updateEvent(Event e);
	 
	 void deleteEvent(int eid);
}
