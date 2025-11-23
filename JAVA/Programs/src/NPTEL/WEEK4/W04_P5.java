package NPTEL.WEEK4;
import java.util.Scanner;

public class W04_P5 {
	
	static class Calculator{
		public int add(int a, int b) {
			return a+b;
		}
		
		
		public void printThreeSum(int x,int y,int z) {
			int sum=add(x,y,z);
			System.out.println("sum of three numbers :"+ sum);
		}


		private int add(int x, int y, int z) {
			
			return x+y+z;
		}
		
	}
	
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int x=sc.nextInt();
		int y=sc.nextInt();
		int z=sc.nextInt();
		Calculator calc= new Calculator();
		int sumTwo=calc.add(a, b);
		System.out.println("Sumof thwo numbers: "+sumTwo);
		
		calc.printThreeSum(x, y, z);
		sc.close();
	}

}


//class Calculator{
//	public void add(int n1, int n2) {
//		System.out.println(n1+n2);
//	}
//	public void add(int n1, int n2, int n3) {
//		System.out.println(n1+n2+n3);
//	}
//}


