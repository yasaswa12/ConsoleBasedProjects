package consoleprojects;

public class SynchronizedBlock {

	public static void main(String[] args) {
		Printer printer=new Printer();
		PrintTask t1=new PrintTask(printer,"yasawa");
		PrintTask t2=new PrintTask(printer,"java");
		t1.start();
		t2.start();
	}

}
class Printer{
	void printDocument(String name) {
		synchronized (this) {
			for(int i=1;i<=5;i++)
				System.out.println(name +": "+i);
		}
		System.out.println("Printing completed");
	}
}
class PrintTask extends Thread{
	private Printer printer;
	private String document;
	
	public PrintTask(Printer printer, String document) {
		super();
		this.printer = printer;
		this.document = document;
	}
	@Override 
	public void run() {
		printer.printDocument(document);
	}
}