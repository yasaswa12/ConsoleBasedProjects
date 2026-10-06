package com.ticketbookingsystem.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ticketbookingsystem.Customer;
import com.ticketbookingsystem.exceptions.CustomerNotFoundException;
import com.ticketbookingsystem.operations.CustomerOperations;
import com.ticketbookingsystem.DBConnection;

public class CustomerService implements CustomerOperations {

    @Override
    public Customer addCustomer(Customer c) {

        String sql = "INSERT INTO customers VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getName());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getPhone());

            ps.executeUpdate();

            return c;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Customer> viewCustomers() {

        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Customer c = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                );

                customers.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return customers;
    }

    @Override
    public Customer searchCustomerById(int cid)
            throws CustomerNotFoundException {

        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        throw new CustomerNotFoundException(
                "Customer not found with ID: " + cid);
    }

    @Override
    public void updateCustomer(Customer c)
            throws CustomerNotFoundException {

        String sql = "UPDATE customers SET name=?, email=?, phone=? " +
                     "WHERE customer_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());
            ps.setInt(4, c.getCustomerId());

            int rows = ps.executeUpdate();

            if (rows == 0) {

                throw new CustomerNotFoundException(
                        "Customer not found with ID: "
                        + c.getCustomerId());
            }

        } catch (CustomerNotFoundException e) {
            throw e;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteCustomer(int cid)
            throws CustomerNotFoundException {

        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cid);

            int rows = ps.executeUpdate();

            if (rows == 0) {

                throw new CustomerNotFoundException(
                        "Customer not found with ID: " + cid);
            }

        } catch (CustomerNotFoundException e) {
            throw e;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}