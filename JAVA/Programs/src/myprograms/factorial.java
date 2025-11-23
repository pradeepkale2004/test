package myprograms;
import java.util.*;

public class factorial {
	
	public static void main(String[] args) {
		System.out.println("Enter the number to check factorial of a number");
		Scanner sc= new Scanner(System.in);
		long fact=1;
		int n1=sc.nextInt();
		for(int i=1;i<=n1;i++) {
			fact=fact*i;
		}
		System.out.println("Factorial of a given number is"+fact);
		
		
	}

}
