package org.tnsif.cg.c2tc.super_this_instanceOf_demo;

class Patient2{
	String patientId = "P0007";
	String patientName =  "Pandav";
	
	Patient2(){
		System.out.println("***Vitals report***\nPatient ID : "+patientId + "\nPatient Name : "+ patientName);
	}
	
}

class InsuredPatient2 extends Patient2{
	String insureId = "STAR01";
	
	InsuredPatient2(){
		super();
		System.out.println("Insuarance Id : "+insureId);
	}
	void report() {
		System.out.println("Bp =  124/83\nBlood Sugar = 140\nO2 Saturation = NORMAL\nConclusion : All vitals are within regulated levels \n***End of Report***");
	}
}

public class SuperOnConstructorDemo {
	
	public static void main(String[] args) {
		InsuredPatient2 ip = new InsuredPatient2();
		ip.report();
	}

}
