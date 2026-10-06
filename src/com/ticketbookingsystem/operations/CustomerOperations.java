package com.ticketbookingsystem.operations;

import java.util.List;
import com.ticketbookingsystem.Customer;
import com.ticketbookingsystem.exceptions.CustomerNotFoundException;



public interface CustomerOperations {


	
	    Customer addCustomer(Customer c);

	    List<Customer> viewCustomers();

	    Customer searchCustomerById(int cid) throws CustomerNotFoundException;

	    void updateCustomer(Customer c) throws CustomerNotFoundException;

	    void deleteCustomer(int cid) throws CustomerNotFoundException;
}
