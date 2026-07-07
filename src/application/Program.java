package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Account;
import exception.AccountException;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter account data");
		System.out.print("Number: ");
		Integer number = sc.nextInt();
		sc.nextLine();
		System.out.print("Holder: ");
		String holder = sc.nextLine();
		System.out.print("Initial balance: ");
		double balance = sc.nextDouble();
		System.out.print("Withdraw Limit: ");
		double withdrawLimit = sc.nextDouble();
		
		Account account = new Account(number, holder, balance, withdrawLimit);
		
		System.out.print("Enter amount for withdraw: ");
		double valor = sc.nextDouble();
		
	try {
		account.withdraw(valor);
		System.out.printf("New balance: %.2f", balance);
		}
		catch (AccountException e) {
			System.out.println(e.getMessage());
		}
	
		sc.close();
	}

}
