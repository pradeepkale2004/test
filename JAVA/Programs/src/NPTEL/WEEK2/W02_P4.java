package NPTEL.WEEK2;
import java.util.Scanner;
public class W02_P4{
	static class Rectangle{
		int length;
		int width;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int l=sc.nextInt();
		int w= sc.nextInt();
		
		Rectangle obj=new Rectangle();
		obj.length=l;
		obj.width=w;
		
		System.out.println("Sum of length and width is: "+(obj.length+obj.width));
		
		
		sc.close();
	}
}



//package NPTEL.WEEK2;
//import java.util.Scanner;
//
//public class W02_P4 {
//	public static void main (String[]args) {
//		Scanner sc=new Scanner(System.in);
//		int n1=sc.nextInt();
//		int n2=sc.nextInt();
//		Rectangle r1=new Rectangle(n1, n2);
//		
//	}
//
//}
//class Rectangle{
//	int length;
//	int width;
//	
//	Rectangle(int a, int b){
//		this.length=a;
//		this.width=b;
//		int sum=length+width;
//		System.out.println("Sum of length and width is: "+sum);
//
//	}
//	
//	
//}
