package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowDemo {

	public static void main(String[] args) throws Exception {
     int age=12;
     if(age<18) {
    	 throw new Exception("You are not Elgible");
     }
     else {
    	 System.out.println("You are Elgible");
     }
     
	}

}
