package com.ticketbookingsystem.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ticketbookingsystem.DBConnection;
import com.ticketbookingsystem.Event;
import com.ticketbookingsystem.exceptions.EventAlreadyExistsException;
import com.ticketbookingsystem.exceptions.EventNotFoundException;

public class EventService implements EventOperations {

	
	
	@Override
	public Event addEvent(Event e) throws EventAlreadyExistsException {

	   String sql = "INSERT INTO events VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

	try (Connection con = DBConnection.getConnection();
		   PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setInt(1, e.getEventId());
		        ps.setString(2, e.getEventName());
		        ps.setString(3, e.getCategory());
		        ps.setString(4, e.getVenue());
		        ps.setDate(5, java.sql.Date.valueOf(e.getDate()));
		        ps.setInt(6, e.getTotalSeats());
		        ps.setInt(7, e.getAvailableSeats());
		        ps.setDouble(8, e.getTicketPrice());

		        ps.executeUpdate();

		        return e;

		    } catch (SQLException ex) {
		        ex.printStackTrace();
		    }

		    return null;
	}

	@Override
	public List<Event> viewEvents() {
		List<Event> events=new ArrayList<>();
		String sql="select * from events";
		try (Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);
				ResultSet rs=ps.executeQuery();){
			while(rs.next()) {
				Event e = new Event(
                        rs.getInt("event_id"),
                        rs.getString("event_name"),
                        rs.getString("category"),
                        rs.getString("venue"),
                        rs.getString("event_date"),
                        rs.getInt("total_seats"),
                        rs.getInt("ticket_price")
                );
				 e.setAvailableSeats(rs.getInt("available_seats"));
				events.add(e);
			}
			}catch(SQLException ex) {
			ex.printStackTrace();
		}
		return events;
	}

	@Override
	public Event searchEventById(int eid)  {
		 String sql = "SELECT * FROM events WHERE event_id = ?";
		try(Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(sql);
			){
			ps.setInt(1, eid);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				Event e = new Event(
                        rs.getInt("event_id"),
                        rs.getString("event_name"),
                        rs.getString("category"),
                        rs.getString("venue"),
                        rs.getString("event_date"),
                        rs.getInt("total_seats"),
                        rs.getInt("ticket_price")
                );
				e.setAvailableSeats(rs.getInt("available_seats"));
				return e;
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		 throw new EventNotFoundException("Event not found with ID: " + eid);
	}

	@Override
	public void updateEvent(Event e) throws EventNotFoundException{
		String sql = "UPDATE events SET event_name=?, category=?, venue=?, " +
	                 "event_date=?, total_seats=?, available_seats=?, " +
	                     "ticket_price=? WHERE event_id=?";
				
		try(Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(sql);){
			ps.setString(1,e.getEventName());
			ps.setString(2, e.getCategory());
            ps.setString(3, e.getVenue());
            ps.setDate(4, java.sql.Date.valueOf(e.getDate()));
            ps.setInt(5, e.getTotalSeats());
            ps.setInt(6, e.getAvailableSeats());
            ps.setDouble(7, e.getTicketPrice());
            ps.setInt(8, e.getEventId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new EventNotFoundException(
                        "Event not found with ID: " + e.getEventId());
            }
			
		}catch (EventNotFoundException ex) {
            throw ex;

        }
		catch(SQLException ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public void deleteEvent(int eid) {
		String sql = "DELETE FROM events WHERE event_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eid);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new EventNotFoundException(
                        "Event not found with ID: " + eid);
            }

        } 
        catch (EventNotFoundException ex) {
            throw ex;
            }catch(Exception e) {
            	e.printStackTrace();
            }
	}
}
