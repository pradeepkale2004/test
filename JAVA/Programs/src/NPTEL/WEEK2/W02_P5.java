package NPTEL.WEEK2;
import java.util.Scanner;

public class W02_P5 {
	static class Circle{
		int radius;
		Circle(int a){
			this.radius=a;
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int r1= sc.nextInt();
		
		Circle c1= new Circle(r1);
		System.out.println("Raidus of the circle is: "+c1.radius);
		sc.close();
	}

}
