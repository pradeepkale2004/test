package NPTEL.WEEK6;
import java.util.Scanner;

public class W06_P2 {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		
		
		try {
			int num1= sc.nextInt();
			int num2= sc.nextInt();
			try {
				int result=num1/num2;
				System.out.println("Division successful "+result);
				
			}catch(ArithmeticException e) {
				System.out.println("Cannot divide by zero");
			}
		}catch(Exception e) {
			System.out.println("An unexpected error occured");
		}
		sc.close();
	}
	

}
