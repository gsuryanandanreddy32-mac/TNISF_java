package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {

		List<String> students=new ArrayList<>();
		  students.add("Ravi");
		  students.add("Surya");
		  students.add("Dheeraj");
		  students.add("Madhu");
		  students.add(1,"Jhon");
		  System.out.println("List "+students);
			System.out.println("Index 2: "+students.get(2));
			students.set(2, "Venu");
			students.remove("Madhu");
			System.out.println("Update list : "+students);
			System.out.println("Has Dheeraj :"+students.contains("Dheeraj"));
			System.out.println("Size :"+students.size());
			Collections.sort(students);
			System.out.println("Sorted list :"+students);

		}

	}