package com.ticketbookingsystem.main;

import java.util.List;

import com.ticketbookingsystem.Event;
import com.ticketbookingsystem.exceptions.EventAlreadyExistsException;
import com.ticketbookingsystem.operations.EventOperations;
import com.ticketbookingsystem.operations.EventService;

public class TestClass {
	static EventOperations eo =new EventService();
	public static void main(String[] args) throws EventAlreadyExistsException {
		
		Event e=new Event(1,"java DEveloper Meetup","IT","Hyderabad", "10/10/26", 100,500);
		
		eo.addEvent(e);
		List<Event> events=eo.viewEvents();
		 for (Event ev : events) {
	            System.out.println(ev.toString());
	        }
	}

}
