package consoleprojects;

import java.util.Scanner;

public class TimeConverter {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
	     System.out.println("Enter seconds to convert into time");
	     int gsec=sc.nextInt();
	     int hrs=gsec/3600;
	     int min=(gsec%3600)/60;
	     int sec=gsec%60;
	     System.out.println("The given seconds can be converted as "+ hrs+" hourse "+min+" Minutes "+
	     sec+" Seconds");
	}

}
