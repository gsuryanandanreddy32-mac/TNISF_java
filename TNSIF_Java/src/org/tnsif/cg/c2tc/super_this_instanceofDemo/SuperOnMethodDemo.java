package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient1{
	String PatientID ="p01";
    String Name = "max";
	

  void ShowBill() {
	  System.out.println("Patient ID: "+PatientID);
	  System.out.println("Nmae: "+ Name);
  }
}
class InsuredPatient1 extends  Patient1
{
	String insuranceCompany="Care Health";
	void ShowBill() {
		super.ShowBill();
		System.out.println("InsuranceCompany; "+insuranceCompany );
	}
	}

public class SuperOnMethodDemo{
	
	public static void main(String[] args) {
		InsuredPatient1 inpatient=new InsuredPatient1();
		inpatient.ShowBill();
	
	}
}