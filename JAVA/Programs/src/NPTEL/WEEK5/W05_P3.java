package NPTEL.WEEK5;
import java.util.Scanner;

public class W05_P3 {
	public static void main(String[]args) {
		int a,b;
		Scanner sc=new Scanner(System.in);
		int result;
		a=sc.nextInt();
		b=sc.nextInt();
		
		//# try block to divide two numbers and display the result
	      try {
	              result = a/b;
	              System.out.print(result);
	     	     }
	          //# catch block to catch the ArithmeticException
	          catch (ArithmeticException e) {
	             System.out.print("Exception caught: Division by zero");
	          }
	      
	      sc.close();
		
	}

}
