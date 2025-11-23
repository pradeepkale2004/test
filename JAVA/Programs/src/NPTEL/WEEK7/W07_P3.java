package NPTEL.WEEK7;
import java.util.Scanner;

public class W07_P3 {
	public static void main(String[]args) {
		Scanner sc= new Scanner (System.in);
		int x=sc.nextInt();
		int y=sc.nextInt();
		
		System.out.println(printSum(x,y));
		
	}

	private static int printSum(int x, int y) {
		// TODO Auto-generated method stub
		int sum=0;
		for (int i=x;i<=y;i++) {
			if (x%i==0) {
				sum=sum+i;
			}
			
		}
		return sum;
	}

}
