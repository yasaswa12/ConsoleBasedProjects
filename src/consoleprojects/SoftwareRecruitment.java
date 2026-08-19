package consoleprojects;

import java.util.Scanner;

public class SoftwareRecruitment {

	public static void main(String[] args) {
    System.out.println("Welcome to Radha software solutions Recruitment Process");
    System.out.println("Enter your Name");
    Scanner sc=new Scanner(System.in);
    String name=sc.nextLine();
    System.out.println("Enter Degree");
    String deg=sc.next();
    System.out.println("Enter Percentage");
    float perc=sc.nextFloat();
    if(perc<60) {
    	System.out.println("You may leave now");
    }else {
    	System.out.println("Rate your coding Skill(1-10)");
        int rating=sc.nextInt();
        System.out.println("Rate your Communication(1-10)");
        int comRate=sc.nextInt();
        if((rating>5&& rating<=10) &&(comRate>5 && comRate<=10)) {
        	System.out.println("Enter your Experience:");
            double exp=sc.nextDouble();
            if(exp>1 && exp<5) {
            	System.out.println("Sorry We dont have vacancies related to your qualifications ");
            }else if(exp>=0 && exp<=1) {
            	 
                System.out.println("Are you Ready for bond:");
                boolean bond=sc.nextBoolean();
                if(bond) {
                	System.out.println("Congratulations !! "+ name);
                }else {
                	System.out.println("You may Leave Now");
                }
            }else {
            	System.out.println("we will get back you soon!");
            }
        }else {
        	System.out.println("You may Leave Now ");
        }
    }
    sc.close();
	}

}
