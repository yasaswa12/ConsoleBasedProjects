package com.ticketbookingsystem.main;

import java.sql.Connection;

import com.ticketbookingsystem.DBConnection;

public class DBTest {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Database connected successfully!");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}