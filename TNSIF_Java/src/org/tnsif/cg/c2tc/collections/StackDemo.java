package org.tnsif.cg.c2tc.collections;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
     Stack <Integer> Stackobj=new Stack<>();
     Stackobj.push(10);
     Stackobj.push(20);
     Stackobj.push(30);
     Stackobj.push(40);
     Stackobj.push(50);
     System.out.println("Stack : "+Stackobj);
     System.out.println("peek : "+Stackobj.peek());
     System.out.println("Remove the element : "+Stackobj.pop());
     System.out.println("Remove the element : "+Stackobj.pop());
     System.out.println("Remaining :"+Stackobj);
	 System.out.println("Is stack Empty :"+Stackobj.isEmpty());
		
	}

}