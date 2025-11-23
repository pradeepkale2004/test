package NPTEL.WEEK1;
import java.util.Scanner;

public class W03_P4 {
	public static void main (String[] args) {
		Scanner sc=new Scanner (System.in);
		int x=sc.nextInt();
		int y=sc.nextInt();
		int q=x/y;
		System.out.println("The Quotient is = "+q);
		int r=x%y;
		System.out.print("The Reminder is = "+r);
		sc.close();
	}

}
