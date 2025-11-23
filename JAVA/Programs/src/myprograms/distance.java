package myprograms;
import java.util.*;

public class distance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int a,u,dist,t=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a");
        a=sc.nextInt();
        System.out.println("Enter the value of u");
        u=sc.nextInt();
        System.out.println("Enter the value of t");
        t=sc.nextInt();
        dist=u*t+(a*(t*t))/2;
        System.out.println("Distance is"+dist);
        
        
	}

}
