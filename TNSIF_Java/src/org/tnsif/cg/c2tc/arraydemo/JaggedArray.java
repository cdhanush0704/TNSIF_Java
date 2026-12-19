package org.tnsif.cg.c2tc.arraydemo;

public class JaggedArray {

	public static void main(String[] args) {

		// declare jagged array
		int[][] arr = new int[3][];// num of grades

		// initialise sub array

		arr[0] = new int[2];// grade 1 has 2 students
		arr[1] = new int[3];// grade 2 has 3 students
		arr[2] = new int[1];// grade 3 has 1 students

		// assign values to the elements

		// first row
		arr[0][0] = 10;
		arr[0][1] = 20;

		// second row
		arr[1][0] = 10;
		arr[1][1] = 60;
		arr[1][2] = 40;
		
		//third row
		arr[2][0] = 20;
		
		//print the elemnts
		
		for(int i = 0; i<arr.length; i++) { //iterate through each grade
			
			for(int j = 0; j<arr[i].length; j++) { //iterate through each student of that particular grade
				
				System.out.println("Grade "+(i+1) + " Student "+ (j+1) +" scored "+arr[i][j]+" points");
			}
			System.out.println("End of Grade "+(i+1)+"\n--------");
		}
		

	}

}
