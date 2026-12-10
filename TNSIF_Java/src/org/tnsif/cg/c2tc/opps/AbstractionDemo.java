package org.tnsif.cg.c2tc.opps;


abstract class ATM
{
	void welcomeMessage()  //concrete method
	{
		System.out.println("Welcome to the ATM");
	}
	abstract void insertCard(); //abstract
	abstract void enterPin();
	abstract void withDraw();
	abstract void checkBalance();
	
}

class SBI extends ATM
{

	@Override
	void insertCard() {
				System.out.println("Card Insert Succesfully");
	}

	@Override
	void enterPin() {
		System.out.println("Pin Entered Succesfully");
		
	}

	@Override
	void withDraw() {
		System.out.println("Enter The Amount to Withdraw");
		System.out.println("Please collect The Cash");
		
	}

	@Override
	void checkBalance() {
		System.out.println("Please Check The Balance");
		
	}

	
}

public class AbstractionDemo {

	public static void main(String[] args) {
		 ATM sbi=new SBI();
		 sbi.welcomeMessage();
		 sbi.insertCard();
		 sbi.enterPin();
		 sbi.withDraw();
		 sbi.checkBalance();
		
	}

}