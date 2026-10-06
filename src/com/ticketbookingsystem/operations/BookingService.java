package com.ticketbookingsystem.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ticketbookingsystem.Booking;
import com.ticketbookingsystem.BookingStatus;
import com.ticketbookingsystem.DBConnection;
import com.ticketbookingsystem.Ticket;
import com.ticketbookingsystem.TicketStatus;
import com.ticketbookingsystem.exceptions.BookingNotFoundException;
import com.ticketbookingsystem.exceptions.SeatUnavailableException;

public class BookingService implements BookingOperations{

	@Override
	public Booking createBooking(Booking booking) throws SeatUnavailableException {
		Connection con = null;
		try {
			con=DBConnection.getConnection();
			con.setAutoCommit(false);
			String seatSql ="SELECT available_seats FROM events WHERE event_id=? FOR UPDATE";
			 PreparedStatement seatPs = con.prepareStatement(seatSql);
			 seatPs.setInt(1, booking.getEvent().getEventId());
			 ResultSet rs = seatPs.executeQuery();
			 if (!rs.next()) {
	                throw new SeatUnavailableException("Event not found!");
	            }

	            int availableSeats = rs.getInt("available_seats");
	            int ticketCount=booking.getTickets().size();
	            if (availableSeats < ticketCount) {
	                throw new SeatUnavailableException(
	                        "Only " + availableSeats + " seats are available!"
	                );
	            }
	            String bookingSql =
	                    "INSERT INTO bookings " +
	                    "(booking_id, customer_id, event_id, total_amount, status) " +
	                    "VALUES (?, ?, ?, ?, ?)";

	            PreparedStatement bookingPs =
	                    con.prepareStatement(bookingSql);

	            bookingPs.setInt(1, booking.getBookingId());
	            bookingPs.setInt(2, booking.getCustomer().getCustomerId());
	            bookingPs.setInt(3, booking.getEvent().getEventId());
	            bookingPs.setDouble(4, booking.getTotalAmount());
	            bookingPs.setString(5, booking.getStatus().name());

	            bookingPs.executeUpdate();
	            String ticketSql =
	                    "INSERT INTO tickets " +
	                    "(ticket_id, event_id, customer_id, seat_number, price, status, booking_id) " +
	                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

	            PreparedStatement ticketPs =
	                    con.prepareStatement(ticketSql);

	            for (Ticket ticket : booking.getTickets()) {

	                ticketPs.setInt(1, ticket.getTicketId());
	                ticketPs.setInt(2, ticket.getEventId());
	                ticketPs.setInt(3, ticket.getCustomerId());
	                ticketPs.setInt(4, ticket.getSeatNumber());
	                ticketPs.setDouble(5, ticket.getPrice());
	                ticketPs.setString(6, ticket.getStatus().name());
	                ticketPs.setInt(7, booking.getBookingId());

	                ticketPs.executeUpdate();
	            }
	            String updateEventSql =
	                    "UPDATE events " +
	                    "SET available_seats = available_seats - ? " +
	                    "WHERE event_id=?";

	            PreparedStatement updatePs =
	                    con.prepareStatement(updateEventSql);

	            updatePs.setInt(1, ticketCount);
	            updatePs.setInt(2, booking.getEvent().getEventId());

	            updatePs.executeUpdate();
	            con.commit();

	            return booking;
		}catch (SeatUnavailableException e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            throw e;

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
		 return null;
	}

	@Override
	public List<Booking> viewBookings() {
		 List<Booking> bookings = new ArrayList<>();

	        String sql = "SELECT * FROM bookings";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {

	                System.out.println(
	                        "Booking ID: " + rs.getInt("booking_id")
	                        + ", Customer ID: " + rs.getInt("customer_id")
	                        + ", Event ID: " + rs.getInt("event_id")
	                        + ", Total: " + rs.getDouble("total_amount")
	                        + ", Date: " + rs.getTimestamp("booking_date")
	                        + ", Status: " + rs.getString("status")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		return bookings;
	}

	@Override
	public Booking searchBookingById(int bid) throws BookingNotFoundException {
		String sql =
                "SELECT * FROM bookings WHERE booking_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Booking ID: "
                        + rs.getInt("booking_id"));

                System.out.println("Customer ID: "
                        + rs.getInt("customer_id"));
                System.out.println("Event ID: "
                        + rs.getInt("event_id"));

                System.out.println("Total Amount: "
                        + rs.getDouble("total_amount"));

                System.out.println("Booking Date: "
                        + rs.getTimestamp("booking_date"));

                System.out.println("Status: "
                        + rs.getString("status"));

                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        throw new BookingNotFoundException(
        		  "Booking not found with ID: " + bid
                );
	}

	@Override
	public void cancelBooking(int bid) throws BookingNotFoundException {
		 Connection con = null;

	        try {

	            con = DBConnection.getConnection();
	            con.setAutoCommit(false);

	            /*
	             * Find event and booking
	             */
	            String findSql =
	                    "SELECT event_id FROM bookings WHERE booking_id=?";

	            PreparedStatement findPs =
	                    con.prepareStatement(findSql);

	            findPs.setInt(1, bid);

	            ResultSet rs = findPs.executeQuery();

	            if (!rs.next()) {
	                throw new BookingNotFoundException(
	                        "Booking not found with ID: " + bid
	                );
	            }
	            int eventId = rs.getInt("event_id");

	            /*
	             * Count tickets
	             */
	            String countSql =
	                    "SELECT COUNT(*) FROM tickets WHERE booking_id=?";

	            PreparedStatement countPs =
	                    con.prepareStatement(countSql);

	            countPs.setInt(1, bid);

	            ResultSet countRs = countPs.executeQuery();

	            int ticketCount = 0;

	            if (countRs.next()) {
	                ticketCount = countRs.getInt(1);
	            }
	            String bookingSql =
	                    "UPDATE bookings SET status=? WHERE booking_id=?";

	            PreparedStatement bookingPs =
	                    con.prepareStatement(bookingSql);

	            bookingPs.setString(
	                    1, BookingStatus.CANCELLED.name()
	            );

	            bookingPs.setInt(2, bid);

	            bookingPs.executeUpdate();

	            /*
	             * Cancel tickets
	             */
	            String ticketSql =
	                    "UPDATE tickets SET status=? WHERE booking_id=?";
	            PreparedStatement ticketPs =
	                    con.prepareStatement(ticketSql);

	            ticketPs.setString(
	                    1, TicketStatus.CANCELLED.name()
	            );

	            ticketPs.setInt(2, bid);

	            ticketPs.executeUpdate();
	            String eventSql =
	                    "UPDATE events " +
	                    "SET available_seats = available_seats + ? " +
	                    "WHERE event_id=?";

	            PreparedStatement eventPs =
	                    con.prepareStatement(eventSql);

	            eventPs.setInt(1, ticketCount);
	            eventPs.setInt(2, eventId);

	            eventPs.executeUpdate();

	            con.commit();

	            System.out.println("Booking cancelled successfully!");
	        } catch (BookingNotFoundException e) {

	            try {
	                if (con != null) {
	                    con.rollback();
	                }
	            } catch (Exception ex) {
	                ex.printStackTrace();
	            }

	            throw e;

	        }  catch (Exception e) {

	            try {
	                if (con != null) {
	                    con.rollback();
	                }
	            } catch (Exception ex) {
	                ex.printStackTrace();
	            }

	            e.printStackTrace();

	        } finally {
	        	 try {
	                 if (con != null) {
	                     con.setAutoCommit(true);
	                     con.close();
	                 }
	             } catch (Exception e) {
	                 e.printStackTrace();
	             }
	         }
	        }
	}


