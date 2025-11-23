import java.util.Scanner;

public class addition {
    public static void main(String[] args) {
        int n1,n2,res;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number");
        n1=sc.nextInt();
        System.out.println("Enter the second number");
        n2=sc.nextInt();
        res=n1+n2;
        System.out.println("Addition of two numbers is"+res);
       
    }
}
