package NPTEL.WEEK1;
import java.util.Scanner;

public class W03_P3 {
	public static void main(String[]args) {
		Scanner in =new Scanner(System.in);
		int number = in.nextInt();
		int i=1;
		in.close();
		
		for(i=1;i<=3; i++) {
			System.out.println(number +" * "+ i +" = "+(number*i));
		}
		System.out.println(number +" * "+ i +" = "+(number*i));
		
		
	}
	
}
