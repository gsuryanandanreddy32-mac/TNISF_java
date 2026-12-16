package org.thsif.cg.c2ct.userdefinedinput;
import java.util.Scanner;
public class ScannerClassDemo {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter your name");
		String studentName = input.nextLine();
		System.out.println("Enter your age");
		int age = input.nextInt();
		System.out.println("Your name is: "+studentName + " your age is: "+age);
		input.close();
		
		
	}

}
