package FixedDepositApplication;

import java.util.Scanner;

public class FDImplementation implements FD{
	
	static Scanner sc=new Scanner(System.in);
	public boolean isPhoneValid() {
		System.out.println("Enter your mobile number");
		String phone=sc.next();
		return phone.matches("^[1-9]{1}[0-9]{9}");
	}
	public boolean isAdharValid() {
		System.out.println("Enter your Adhar number");
		String adhar=sc.next();
		return adhar.matches("^[1-8]{1}[0-9]{11}");
	}
	public boolean isPanValid() {
		System.out.println("Enter your pan number");
		String pan=sc.next();
		return pan.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}");
	}
	
	 public String getName() {
		System.out.print("Enter your name:");
		String name=sc.next();
		return name;
	}
	public int getAge() {
		System.out.print("Enter your Age:");
		int age=sc.nextInt();
		return age;
	}
	public double getDepositAmount() {
		System.out.print("Enter Deposit Amount:");
		double amount=sc.nextDouble();
		return amount;
	}
	public double getFDTenure() {
		System.out.print("Enter FD Tenure:");
		double tenure=sc.nextInt();
		return tenure;
	}
	
	
	public  void getDetails(double amount, double roi, double tenure) {
		System.out.println("Deposit: "+ amount);
		System.out.println("Intrest: "+ roi);
		System.out.println("Tenure: "+tenure);
		System.out.println("Maturity Amount: "+getmaturityAmo(amount,roi));
	}
	 public double getmaturityAmo(double amount, double roi) {
		double intrest=amount*roi/100;
		return amount+intrest;
	}
	 public double getCustomerType(int age,double roi) {
		if(age>20 && age<45) {
			return roi;
		}else if(age >=45) {
			return roi+0.5;
		}
		return roi;
	}
	public  double getROI(double tenure) {
		double roi=1;
		if(tenure>=1 && tenure< 2) {
			roi+=6.5;
		}else if(tenure>=2 && tenure<3) {
			roi+=7;
		}
		else if(tenure>=3 && tenure<5) {
			roi+=7.5;
		}else {
			roi+=8.0;
		}
		return roi;
	}

}
