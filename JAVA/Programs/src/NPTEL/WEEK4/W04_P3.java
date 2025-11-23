package NPTEL.WEEK4;
import java.util.Scanner;

class Account{
	private int balance;
	public void setBalance(int balance) {
		this.balance=balance;
	}
	public int getBalance() {
		return balance;
	}
}

public class W04_P3 {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int balance=sc.nextInt();
		Account a1=new Account();
		a1.setBalance(balance);
		System.out.println("Account balance is: "+a1.getBalance());
		sc.close();
	}

}
