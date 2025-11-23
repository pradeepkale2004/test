package NPTEL.WEEK6;
import java.util.Scanner;

public class W06_P1 {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		
		try {
			int result=n1/n2;
			System.out.println("Result is: "+result);
		}
		catch(ArithmeticException e) {
			System.out.println("Cannot divide by zero");
		}
	sc.close();
	}
	

}
