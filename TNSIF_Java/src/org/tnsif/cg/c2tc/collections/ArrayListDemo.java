package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Array list - student names
		
		List<String> students = new ArrayList<>();
		
		students.add("Ravi");
		students.add("Ramesh");
		students.add("Raful");
		students.add("Rakhi");
		students.add(1,"Ragi");
		
		System.out.println("List : "+students);
		
		System.out.println("Index 2 : "+students.get(2));
		
		students.set(1, "Rani");
		System.out.println("List updated : "+students);
		
		students.remove("Raful");
		System.out.println("Final List : "+students);
		
		System.out.println("Is Ramesh Present : \n"+students.contains("Ramesh"));
		
		System.out.println("List Size : "+students.size());
		
		Collections.sort(students);
		System.out.println("Sorted List : "+students);
		
	
	}

}
