package org.tnsif.cg.c2tc.lambdaexp;

@FunctionalInterface
interface Bonus1
{
	double calculate(double salary);
}

public class LambdaWithOnePara {

	public static void main(String[] args) {
		
		Bonus1 bonus = salary -> salary*10/100; // single line implementation can be written without block -- lambda expression
		
		double res = bonus.calculate(40000);
		
		System.out.println("Bonus : "+res);

	}

}
