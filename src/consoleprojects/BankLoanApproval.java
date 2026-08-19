package consoleprojects;

import java.util.Scanner;

public class BankLoanApproval {
//WAP to bank loan approval
	public static void main(String[] args) {

		System.out.println("Welcome to  SBI Bank Loan Approval System ");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name?");
		String name=sc.nextLine();
		System.out.println("Enter your Monthly Salary");
		double sal=sc.nextDouble();
		if(name.length()>0 && sal>=50000) {
			
			System.out.println("Enter your Credit Score");
			float cScore=sc.nextFloat();
			if(cScore>=750) {
				
				System.out.println("Enter your age");
				int age=sc.nextInt();
				if(age>=20 && age<=61) {
					
					System.out.println("Enter youe Employement Status");
					boolean eStatus=sc.nextBoolean();
					if(eStatus) {
						

						System.out.println("Is Existing Loan?");
						boolean eLoan=sc.nextBoolean();
						if(eLoan) {
							System.out.println("Rejected");
						}else {
							
							System.out.println("Enter your Property Value");
							double pVal=sc.nextDouble();
							System.out.println("Enter Loan Amount");
							double loanAm=sc.nextDouble();
							if(pVal>=loanAm*2 ) {
								System.out.println("Congratulations!! Mr/Ms."+ name);
								System.out.println("Loan Approved");
								System.out.println("Process started");
							}else {
								System.out.println("Loan Rejected");
							}
						}
					}else {
						System.out.println("Must be Permanent Employee!");
					}
				}else {
					System.out.println("Age Not Eligible!");
				}
			}else {
				System.out.println("Poor Credit Score");
				System.out.println("Loan Rejected !");
			}
		}else {
			System.out.println("Loan Rejected");
		}
	System.out.println("Thank You !!!");
	sc.close();
	}

}
