package NPTEL.WEEK3;
import java.util.Scanner;

class Student{
	private String name;
	private int age;
	
	Student(String name, int age){
		this.age=age;
		this.name=name;
	}
	public String getName() {
		return name;
		
	}
	public int getAge() {
		return age;
		
	}
	
	public static void main(String []args) {
		Scanner scanner = new Scanner(System.in);
		String name=scanner.next();
		int age = scanner.nextInt();
		
		Student student = new Student (name, age);
		
		System.out.print("Name :"+student.getName() +", Age: "+ student.getAge());
		
		scanner.close();
		
		
		
	}
}

