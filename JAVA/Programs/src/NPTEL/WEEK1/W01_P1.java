package NPTEL.WEEK1;
import java.util.Scanner;

public class W01_P1 {
	public static void main(String []args) {
		int num;
		Scanner sc=new Scanner(System.in);
		num=sc.nextInt();
		if(num>0) {
			System.out.println("Positive");
		}
		else {
			System.out.println("Negative");
		}
		sc.close();
		
	}
	

}
