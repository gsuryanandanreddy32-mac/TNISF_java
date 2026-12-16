package org.tnsif.cg.c2tc.opps;

class Employee5{
	int employeeId;
	String employeeName;
	String department;
	double salary;	
	
	Employee5(){
	}
	Employee5(int employeeId,String employeeName)
	{
		
		this.employeeId=employeeId;
		this.employeeName=employeeName;
	}
	 Employee5(int employeeId,String employeeName,String department )
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.department=department;
	}
	 Employee5( int employeeId,String employeeName,String department,double salary)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.department=department;
		this.salary=salary;
	}
	void displayPlayer()
	{
		System.out.println("employeeId :"+employeeId);
		System.out.println("employeeName : "+employeeName);
		System.out.println("department: "+department);
		System.out.println("salary : "+salary);
		System.out.println("--------");	
}
}
public class ConstructorOverLoadingDemo {
  public static void main(String[] args) {
	  Employee5 em=new Employee5();
	  Employee5 em1=new Employee5(248,"jonsnow","sales");
	  Employee5 em2=new Employee5(248,"jonsnow","sales");
	  Employee5 em3=new Employee5(248,"jonsnow","sales",49000);
	  
	  em.displayPlayer();
	  em1.displayPlayer();
	  em2.displayPlayer();
	  em3.displayPlayer();
  }
}
