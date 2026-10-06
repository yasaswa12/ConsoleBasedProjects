package com.ticketbookingsystem.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ticketbookingsystem.Ticket;
import com.ticketbookingsystem.TicketStatus;
import com.ticketbookingsystem.DBConnection;

public class TicketService {

    // CREATE TICKET
    public Ticket addTicket(Ticket t) {

        String sql = "INSERT INTO tickets VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, t.getTicketId());
            ps.setInt(2, t.getEventId());
            ps.setInt(3, t.getCustomerId());
            ps.setInt(4, t.getSeatNumber());
            ps.setDouble(5, t.getPrice());
            ps.setString(6, t.getStatus().name());

            ps.executeUpdate();

            return t;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // VIEW ALL TICKETS
    public List<Ticket> viewTickets() {

        List<Ticket> tickets = new ArrayList<>();

        String sql = "SELECT * FROM tickets";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Ticket t = new Ticket(
                        rs.getInt("ticket_id"),
                        rs.getInt("event_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("seat_number"),
                        rs.getDouble("price")
                );

                t.setStatus(
                        TicketStatus.valueOf(rs.getString("status"))
                );

                tickets.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tickets;
    }

    // CANCEL TICKET
    public void cancelTicket(int ticketId) {

        String sql =
                "UPDATE tickets SET status=? WHERE ticket_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, TicketStatus.CANCELLED.name());
            ps.setInt(2, ticketId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}