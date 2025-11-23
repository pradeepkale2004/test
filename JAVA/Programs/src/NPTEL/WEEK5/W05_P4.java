package NPTEL.WEEK5;
import java.util.Scanner;
import java.util.InputMismatchException;

public class W05_P4 {
	public static void main(String []args) {
		Scanner sc= new Scanner(System.in);
		int length=sc.nextInt();
		int[] name=new int[length];
		int sum=0;
		
		
		/* 
		Define try-catch block to save user input in the array "name"
		If there is an exception then catch the exception otherwise print the total sum of the array. 
		*/


		     try{
		       for(int i=0;i<name.length;i++) {
		    	   name[i]=sc.nextInt();
		       }
		       for(int i=0;i<name.length;i++) {
		    	   sum=sum+name[i];
		       }
		       System.out.println(sum);
		     }
		       catch(InputMismatchException e) {
		        System.out.print("You entered bad data.");
		     }
		     sc.close();
	}

}
