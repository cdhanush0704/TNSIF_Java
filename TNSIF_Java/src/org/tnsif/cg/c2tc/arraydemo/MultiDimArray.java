package org.tnsif.cg.c2tc.arraydemo;

import java.util.Scanner;

public class MultiDimArray {

	public static void main(String[] args) {
		
		//Simple Two dimensional Array
		
		int arr1[][] = {{2,3},{1,4}};
		
		System.out.println("Example of Simple 2D Array");
		for (int i = 0; i<2; i++) {
			for (int j = 0; j<2;j++) {
				System.out.print(arr1[i][j]+" ");
			}
			System.out.println();
		}
		
		System.out.println("----------------------------");
		
		//User defined input for two dimensional array
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Example of User defined 2D Array");
		
		System.out.println("enter number of rows :");
		int rows = sc.nextInt();
		
		System.out.println("enter number of columns :");
		int col = sc.nextInt();
		
		int arr[][] = new int[rows][col];
		System.out.println("enter the elements for 2d Array  :");
		for(int i = 0; i<rows; i++) {
			for(int j=0; j<col; j++) {
				
				arr[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("-----------\nThe 2D Array is represented below");
		for(int i = 0; i<rows; i++) {
			for(int j=0; j<col; j++) {
				
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		sc.close();

	}

}
