package org.tnsif.cg.c2tc.opps;

	class Employee1
	{
		private String name;
		private int employeeid;
		private double salary;
		
		public void setName(String name) {
			this.name = name;
		}
		
		public String getName() {
			return name;
		}
		
		public void setEmployeeid(int employeeid) {
			this.employeeid = employeeid;
		}
		
		public int getEmployeeid() {
			return employeeid;
		}
		
		public void setSalary(double salary) {
			this.salary = salary;
		}
		
		public double getSalary() {
			return salary;
		}

	}
      
	public class Encapsulation {

		public static void main(String[] args) {
			Employee1 emp=new Employee1();
			emp.setName("Surya");
			emp.setEmployeeid(248);
			emp.setSalary(45000);
			
			System.out.println("Employee id:"+ emp.getEmployeeid() );
			System.out.println("Employee Name:"+ emp.getName());
			System.out.println("Employee Salary:"+ emp.getSalary());
			
			
			
		}

	}




