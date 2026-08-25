package Rahulshettypractice;

import java.util.ArrayList;

public class arraylist {

    public void test() {

        ArrayList<String> a = new ArrayList<>();

        a.add("rahul");
        a.add("java");
        a.add("java");

        System.out.println(a);

        a.add(0, "student");

        System.out.println(a);

        System.out.println(a.get(2));
        System.out.println(a.contains("java"));
        System.out.println(a.indexOf("rahul"));
        System.out.println(a.isEmpty());
        System.out.println(a.size());
    }

    public void test2() {

        ArrayList<String> a1 = new ArrayList<>();

        a1.add("rahul");
        a1.add("java");
        a1.add("java");

        System.out.println(a1);

        a1.add(0, "student");

        System.out.println(a1);

        for (String element : a1) {
        	System.out.println("------------------------");
        	System.out.println(element);
        	System.out.println("------------------------");
        }

        System.out.println(a1.get(2));
        System.out.println(a1.contains("java"));
        System.out.println(a1.indexOf("rahul"));
        System.out.println(a1.isEmpty());
        System.out.println(a1.size());
    }

    public static void main(String[] args) {

        arraylist obj = new arraylist();

        obj.test();
        obj.test2();
    }
}