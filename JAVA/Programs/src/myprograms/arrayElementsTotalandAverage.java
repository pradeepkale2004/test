package myprograms;
import java.util.*;

public class arrayElementsTotalandAverage {
	static int avg;

	public static void main(String... harshas) {
		int arry[]=new int[5];
		int element,count=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Array Elements");
		for(int i=0;i<arry.length;i++) {
			arry[i]=sc.nextInt();
		}
		System.out.println("Array Elements are");
		for(int i=0;i<arry.length;i++) {
			System.out.println(arry[i]);
		}
		for(int i=0;i<arry.length;i++) {
			count=count+arry[i];
		}
		System.out.println("Count is"+count);
		for(int i=0;i<arry.length;i++) {
			
		}
		System.out.println("Average of array elements are"+avg);
		sc.close();
	}
	

}
