package com.ticketbookingsystem;

public class Customer {
	//Parametrized Constructor
	public Customer(int customerId, String name, String email, String string) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.phone = string;
	}
	//fields
	private int customerId;
	private String name;
	private String email;
	private String phone;
	
	//Getters And Setters
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
	//toString()
	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", name=" + name + ", email=" + email + ", phone=" + phone + "]";
	}
}
