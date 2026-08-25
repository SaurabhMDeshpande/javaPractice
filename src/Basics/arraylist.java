package Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class arraylist {

	public static void main(String[] args) {
		ArrayList<String> a = new ArrayList<>();
		a.add("a");
		a.add("b");
		a.get(0);
		System.out.println(a);

		for (String val : a) {
			System.out.println(val);
		}
		// item is present
		System.out.println(a.contains("a"));

		// convert array to arrayList
		String[] name = { "rahul", "shetty", "selenium" };

		List<String> nameArraylist = Arrays.asList(name);
		nameArraylist.contains("rahul");

	}

}
