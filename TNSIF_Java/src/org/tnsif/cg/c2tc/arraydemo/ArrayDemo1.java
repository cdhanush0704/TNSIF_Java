package org.tnsif.cg.c2tc.arraydemo;

public class ArrayDemo1 {

	public static void main(String[] args) {
		
		//static initialisation of array
		int nums[] = {5,6,7};
		
		System.out.println("the value of 2nd index :"+nums[2]);//o/p:6
		
		//reinitialising a value to an index
		nums[2] = 9;
		
		System.out.println("the value of 2nd index after re initialising :"+nums[2]);
		
		//Dynamic initialisation
		
		int numArray[] = new int[4];
		
		numArray[0]=2;
		numArray[1]=4;
		numArray[2]=6;
		numArray[3]=8;
		
		System.out.println("The contents of dynamic array is ");
		
		for(int i = 0; i<=3;i++) {
			System.out.println("Index "+i+" : "+numArray[i]);
		}
	}

}
