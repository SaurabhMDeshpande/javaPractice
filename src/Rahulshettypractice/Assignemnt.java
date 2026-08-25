package Rahulshettypractice;

import java.util.ArrayList;
import java.util.List;

public class Assignemnt {

	public static void main(String[] args) {

		List<String> fruits = new ArrayList<String>();
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("cherry");
		fruits.add("mango");
		fruits.add("apple");
		System.out.println(fruits);
		fruits.remove("apple");
		System.out.println(fruits);
		System.out.println(fruits.contains("orange"));
		System.out.println(fruits.size());
		
		for(int i=0;i<fruits.size();i++) {
			
			System.out.println("index "+i);
			System.out.println("value "+fruits.get(i));
		
			
		}
		
		
		
			
		}
		
	
		
		
		
		

	}


