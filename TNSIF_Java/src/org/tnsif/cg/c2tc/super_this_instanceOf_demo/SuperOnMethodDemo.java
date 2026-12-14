package org.tnsif.cg.c2tc.super_this_instanceOf_demo;


class Patient1{
	String patientId = "P201";
	String name = "Suresh";
	
	
	void showBill() {
		System.out.println("This is a system generated invoice \n***inclusive of all GST***");
	}
}

class InsuredPatient1 extends Patient1{
	
	String cmpname = "Star health";
	
	void showBill() {
		System.out.println("Insurance covered by "+cmpname);
		super.showBill();
	}

	
}

public class SuperOnMethodDemo {

	public static void main(String[] args) {
		
		InsuredPatient1 ip = new InsuredPatient1();
		
		System.out.println("***BMNVTSFA INVOICE***");
		System.out.println("Patient ID : "+ ip.patientId);
		System.out.println("Patient Name : "+ ip.name);
//		System.out.println("Insurance Company : "+ ip.cmpname);
		ip.showBill();
		

	}

}
