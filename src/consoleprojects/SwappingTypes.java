package consoleprojects;

public class SwappingTypes {

	public static void main(String[] args) {
   // Swapping using temp var
		int a=10;
		int b=20;
		
		int temp=0;
		System.out.println("Before Swapping: "+ a+" "+ b);
		temp=a;
		a=b;
		b=temp;
		System.out.println("After Swapping: "+ a+" "+ b);
	//swapping without temp
		 a=a+b;//10+20
		b=a-b;//30-10
		a=a-b;//30-20
		System.out.println("After Swapping: "+ a+" "+ b);
	// Swapping using bitwise operators
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("After Swapping: "+ a+" "+ b);
	}

}
