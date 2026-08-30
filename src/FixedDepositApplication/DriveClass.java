package FixedDepositApplication;

public class DriveClass extends FDImplementation{

	public static void main(String[] args) {
			System.out.println("Welcome to Fixed Deposit Management System");
			 DriveClass f1=new DriveClass();
			 
			String name=f1.getName();
			int age=f1.getAge();
			double FDamount=f1.getDepositAmount();
			double tenure=f1.getFDTenure();
			if(FDamount >=1000.0 && tenure>1 ) {
				System.out.println("Getting to Personal details:");
				if(f1.isPhoneValid() && f1.isPanValid() && f1.isAdharValid()) {
				double roi=f1.getROI( tenure);
				roi=f1.getCustomerType(age,roi);
				System.out.println("your Deposit is successfull. Your Details:");
				f1.getDetails(FDamount,roi,tenure);
				}else {
					System.err.println("Something went wrong");
				}
				
			}else {
				System.err.println("Amount must greater than 1000 and tenure greater than 1 year.");
			}
			
	}

}
