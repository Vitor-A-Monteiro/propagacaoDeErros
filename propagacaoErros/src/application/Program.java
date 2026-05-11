package application;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.entities.Account;
import model.exceptions.DomainException;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 
		Account account = null;

try {
		System.out.println("Enter account number");
		int number =sc.nextInt();
		sc.nextLine();
		
		System.out.print("Holder:");
		String holder = sc.nextLine();
		
		System.out.println("Balance:");
		Double balance =sc.nextDouble();
		
		System.out.println("withdrawLimit:");
		Double withdrawLimit =sc.nextDouble();
		account = new Account (number, holder , balance, withdrawLimit);
		
		System.out.print("Deposit or Withdraw? (D/W) ");
		char ch =sc.next().charAt(0);
		System.out.print("Enter Amount: ");
		Double amount =sc.nextDouble();
		
		if (ch == 'd') {
	      account.deposit(amount);
		}else
			account.withdraw(amount);
		
		System.out.println(
				"number:"+ account.getNumber() +" "+
	            "Holder:"+account.getHolder()+" "+
			    "Balance"+account.getBalance()+" "+
	            "WithdrawLimit"+" "+account.getWithdrawLimit());
		  
}
catch (DomainException e) {
	System.out.println("Erro na conta bancária: " + e.getMessage());
}
catch (InputMismatchException e) {
	System.out.println("Erro de formatação");
}


finally {
	sc.close();
}
}
}