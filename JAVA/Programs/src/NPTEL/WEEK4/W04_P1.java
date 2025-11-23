package NPTEL.WEEK4;
import java.util.Scanner;


class Student{
	int rollNo;
	Student(int rollNo){
		this.rollNo=rollNo;
	}
}

public class W04_P1 {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int roll=sc.nextInt();
		Student s1=new Student(roll);
		System.out.println("Roll no is: "+s1.rollNo);
		sc.close();
		
	}

}
