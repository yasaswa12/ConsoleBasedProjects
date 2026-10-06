package com.ticketbookingsystem.operations;

import java.util.List;

import com.ticketbookingsystem.Booking;
import com.ticketbookingsystem.exceptions.BookingNotFoundException;
import com.ticketbookingsystem.exceptions.SeatUnavailableException;

public interface BookingOperations {
	

	    Booking createBooking(Booking booking) throws SeatUnavailableException;

	    List<Booking> viewBookings();

	    Booking searchBookingById(int bid) throws BookingNotFoundException;

	    void cancelBooking(int bid) throws BookingNotFoundException;
	}
