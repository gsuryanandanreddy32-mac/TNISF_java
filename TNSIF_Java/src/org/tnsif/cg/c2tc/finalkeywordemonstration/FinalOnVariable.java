package org.tnsif.cg.c2tc.finalkeywordemonstration;

public class FinalOnVariable {

	public static void main(String[] args) {
		final String BANK_NAME = "ICICI Bank";
		final double MIN_BALANCE = 1000;
		final long ACCOUNT_NUMBER = 1001;

		double balance = 500;
		double withdrawAmount = 2000;

		System.out.println("Bank : " + BANK_NAME);
		System.out.println("Account no : " + ACCOUNT_NUMBER);

		// withdraw
		if (balance - withdrawAmount >= MIN_BALANCE) {     // no semicolon here
			balance = balance - withdrawAmount;
			System.out.println("Withdraw : " + withdrawAmount);
			System.out.println("Balance : " + balance);
		} else {
			System.out.println("Insufficient Balance");
		}
	}
}
	
	
	

