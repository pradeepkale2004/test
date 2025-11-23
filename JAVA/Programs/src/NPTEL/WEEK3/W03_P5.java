package NPTEL.WEEK3;
import java.util.Scanner;


	class cls1{
		void add(int p, int q) {
			System.out.println(p+q);	
		}
	}
	class cls2 extends cls1{  
		void mul(int p,int q) {
			System.out.println(p*q);
		}
		void fun(int p,int q) {
			System.out.println((p*p)+(q*q));
		}
		
	}
	public class W03_P5 {
		public static void main(String[]args) {
			Scanner sc=new Scanner(System.in);
			int n1=sc.nextInt();
			int n2=sc.nextInt();
			cls2 ob=new cls2();
			ob.add(n1,n2);
			ob.mul(n1, n2);
			ob.fun(n1, n2);
			sc.close();
		}

}
