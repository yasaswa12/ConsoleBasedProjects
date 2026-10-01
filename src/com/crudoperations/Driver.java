package com.crudoperations;

public class Driver {

	public static void main(String[] args) {
		Employee emp1=new Employee(1,"yasaswa",1000090);
		EmpDAO e=new EmpDAO();
		Employee emp2=new Employee(2,"sudheer",100000);
		e.addEmp(emp2);
		e.getEmployees();
		e.deleteEmp(2);
		e.getEmployees();
	}

}
