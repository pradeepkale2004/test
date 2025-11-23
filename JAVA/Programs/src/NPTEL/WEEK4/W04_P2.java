package NPTEL.WEEK4;
import java.util.Scanner;

class car{
	public int speed;
}

public class W04_P2 {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		int speed=sc.nextInt();
		car c1= new car();
		c1.speed=speed;
		System.out.println("Spweed is: "+c1.speed);
		sc.close();
	}

}
