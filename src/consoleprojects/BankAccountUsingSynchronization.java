package consoleprojects;

public class BankAccountUsingSynchronization {

	public static void main(String[] args) throws InterruptedException {
		
		BankAccount account=new BankAccount();
		Customer c1=new Customer(account, 6000);
		Customer c2=new Customer(account,5000);
		c1.setName("C-1 customer");
		c2.setName("C-2 customer");
		c1.start();
		c2.start();
		c1.join();
		c2.join();
		System.out.println("Final balance"+account.getBalance());
	}

}
class BankAccount{
	private int balance=10000;
	synchronized void withdraw(int amount) {
		System.out.println(Thread.currentThread().getName()+"is checking balance");
		if(balance>= amount) {
			System.out.println("withdrawl started");
			balance-=amount;
			System.out.println("Remainig balance= "+ balance);
		}else {
			System.out.println("Insufficient balance");
		}
	}
	int getBalance() {
		return balance;
	}
}

class Customer extends Thread{
	private BankAccount account;
	private int amount;
	
	public Customer(BankAccount account, int amount) {
		super();
		this.account = account;
		this.amount = amount;
	}
	@Override
	public void run() {
		account.withdraw(amount);
	}
	
}