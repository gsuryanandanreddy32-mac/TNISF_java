package org.tnsif.cg.c2tc.javabasic;

public class VariableDemo {

     int price=490; //instant variable
     void print()
     {
    	 String msg = "THank you for shopping"; //local variable
    	 System.out.println(msg);
     }
     static String message = "welcome to capgamini coading center";  //static variable
     
     
     public static void main(String[] args) {
    	 VariableDemo obj=new VariableDemo();
    	 System.out.println(obj.price);//instant var
    	 System.out.println(message);
    	 obj.print();
     }
	}