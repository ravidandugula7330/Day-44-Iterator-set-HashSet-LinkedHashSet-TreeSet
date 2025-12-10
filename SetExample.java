package com.codegnan.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetExample {

	public static void main(String[] args) {
		//has set
		Set<Employee> hashSet = new HashSet<>();
		hashSet.add(new Employee(118, "vinay", 30000, "hyd"));
		hashSet.add(new Employee(108, "sanju", 60000, "hyd"));
		hashSet.add(new Employee(88, "akhi", 70000, "bng"));
		hashSet.add(new Employee(99, "sneha", 40000, "vjy"));
		hashSet.add(new Employee(77, "sriya", 25000, "hyd"));
		System.out.println(hashSet);
		for (Employee emp : hashSet) {
			System.out.println(emp);
		}
		//linked HashSet
		System.out.println("Linked HashSet");
		Set<Employee> linkedHashSet = new LinkedHashSet<>();
		linkedHashSet.add(new Employee(118, "vinay", 30000, "hyd"));
		linkedHashSet.add(new Employee(108, "sanju", 60000, "hyd"));
		linkedHashSet.add(new Employee(88, "akhi", 70000, "bng"));
		linkedHashSet.add(new Employee(99, "sneha", 40000, "vjy"));
		linkedHashSet.add(new Employee(77, "sriya", 25000, "hyd"));
		System.out.println(linkedHashSet);
		for (Employee emp : linkedHashSet) {
			System.out.println(emp);
		}
		// Tree set
		System.out.println("TreeSet");
		Set<String> t = new TreeSet<>();
		t.add("samantha");
		t.add("alia");
		t.add("Sunny");
		t.add("Katrina");
		t.add("ganga");
		System.out.println(t);

		/*
		System.out.println("TreeSet with custom Object");
		Set<Employee> treeSet = new TreeSet<>();
		treeSet.add(new Employee(118, "vinay", 30000, "hyd"));
		treeSet.add(new Employee(108, "sanju", 60000, "hyd"));
		treeSet.add(new Employee(88, "akhi", 70000, "bng"));
		treeSet.add(new Employee(99, "sneha", 40000, "vjy"));
		treeSet.add(new Employee(77, "sriya", 25000, "hyd"));
		System.out.println(treeSet);
		for (Employee emp : treeSet) {
			System.out.println(emp);
		}
		*/

	}
}