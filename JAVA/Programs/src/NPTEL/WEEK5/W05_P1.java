package NPTEL.WEEK5;
import java.util.Scanner;

interface Number{
	int findSqr(int i);
}

class A implements Number{

	@Override
	public int findSqr(int i) {
		// TODO Auto-generated method stub
		return i*i;
	}
	
}

public class W05_P1 {
	public static void main(String []args) {
		A a= new A();
		Scanner sc= new Scanner(System.in);
		int i=sc.nextInt();
		System.out.print(a.findSqr(i));
		sc.close();
	}

}
