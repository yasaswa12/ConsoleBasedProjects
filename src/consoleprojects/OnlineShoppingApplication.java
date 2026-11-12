package consoleprojects;

public class OnlineShoppingApplication {

	public static void main(String[] args) throws InterruptedException {
		PaymentTask payment=new PaymentTask();
		 NotificatinTask notification=new NotificatinTask();
		 InventoryTask inventory = new InventoryTask();
		 payment.start();
		 inventory.start();
		 payment.join();
		 notification.start();
	}

}

class PaymentTask extends Thread{
	@Override
	public void run() {
		System.out.println("Payment processing started");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}
		System.out.println("Payment Completed");
	}
}
class NotificatinTask extends Thread{
	@Override
	public void run() {
		System.out.println("order confirmation sent");
	}
}
class InventoryTask extends Thread{
	@Override
	public void run() {
		System.out.println("Inventory updated");
	}
}