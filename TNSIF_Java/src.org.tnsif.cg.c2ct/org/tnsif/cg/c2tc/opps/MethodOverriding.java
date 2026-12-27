package org.tnsif.cg.c2tc.opps;

class Bank                                   // Parent class
{
	void getLoanInterest()
	{
		System.out.println("General Interest rate");
	}
}

class SBI1 extends Bank                       // Child class 1
{
	@Override
	void getLoanInterest()                   // same name, same parameters
	{
		System.out.println("SBI Interest rate: 7%");
	}
}

class HDFC extends Bank                      // Child class 2
{
	@Override
	void getLoanInterest()
	{
		System.out.println("HDFC Interest rate: 7.6%");
	}
}

public class MethodOverriding {              // public class name = file name

	public static void main(String[] args) {
		Bank bank = new Bank();
		Bank sbi1 = new SBI1();                // parent reference, child object
		Bank hdfc = new HDFC();

		bank.getLoanInterest();
		sbi1.getLoanInterest();
		hdfc.getLoanInterest();
	}
}