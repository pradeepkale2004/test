
package myprograms;
import java.util.Scanner;

public class PrimeorNot {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		int count=0;
//		for (int i=1;i<=num;i++) {
//			if(num%i == 0) {
//				++count;
//			}
//		}
//		if(count == 2) {
//			System.out.print("Prime Number");
//		}
//		else {
//			System.out.print("Not Prime Number");
//		}
		
		for (int i=2;i<num;i++) {
			count=num%i;
		}
			if(count == 0) {
				System.out.println("Number is orime");
			}
			else {
				System.out.println("Number is not prime");
			}
		
		sc.close();
	}

}
