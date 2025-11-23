package NPTEL.WEEK4;
import java.util.Scanner;

class Employee{
	protected double salary;
	
}
class Manager extends Employee{
	
}

public class W04_P4 {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		Double sl=sc.nextDouble();
		Manager m1=new Manager();
		m1.salary=sl;
		System.out.println("Salary is: "+m1.salary);
		sc.close();
		
		
	}

}
