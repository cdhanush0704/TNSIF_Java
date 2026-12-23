package org.tnsif.cg.c2tc.lambdaexp;

@FunctionalInterface
interface Bonus2{
	double totalSal(double bonus, double sal);
}

public class LambdaWithTwoPara {

	public static void main(String[] args) {
		
		Bonus2 totalSalary = (bonus, sal)-> { double b = sal*bonus/100;
												sal += b; 
												return sal;};
												
		double ts = totalSalary.totalSal(10, 35000);
		System.out.println("Total Salary including bonus : "+ts);

	}

}
