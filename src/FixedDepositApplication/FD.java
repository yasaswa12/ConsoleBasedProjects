package FixedDepositApplication;

public interface FD {
	boolean isPhoneValid();
	boolean isAdharValid();
	boolean isPanValid() ;
	String getName() ;
	int getAge() ;
	double getDepositAmount();
	double getFDTenure();
	public double getmaturityAmo(double amount, double roi);
	public  double getROI(double tenure);
	
}
