package com.codegnan.collections;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class cursoresExamples {

	public static void main(String[] args) {
		Vector<Integer> v=new Vector<>();
		for(int i=0;i<=10;i++) {
			v.add(i);
		}
		System.out.println(v);
		
		//Enumerator method
		Enumeration<Integer> e=v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		//Iterator method
		System.out.println("Using Iterator");
		ArrayList<Integer> a=new ArrayList<>();
		for(int i=0;i<=10;i++) {
			a.add(i);
		}
		System.out.println(a);
		Iterator<Integer> itr=a.iterator();
		while(itr.hasNext()) {
			Integer i=(Integer)itr.next();
			if(i%2==0) {
				System.out.println(i);
			}else {
				itr.remove();
			}
			
		}
		System.out.println(a);
		
		// ListIterator
		System.out.println("List Iterator");
		ArrayList<String>l=new ArrayList<>();
		l.add("balakrishna");
		l.add("chiru");
		l.add("venky");
		l.add("krishna");
		l.add("Sridevi");
		System.out.println(l);
		
		//printing in forward direction
		System.out.println("Elements foraward Direction");
		ListIterator<String>itr1=l.listIterator();
		while(itr1.hasNext()) {
			System.out.println("next index : "+itr1.nextIndex());
			String s=itr1.next();
			System.out.println(" Elements : "+s);
			if(s.equals("venky")) {
				System.out.println("removing venky");
				itr1.remove();
			}
			if(s.equals("chiru")) {
				System.out.println("replacing chiru with cherry");
				itr1.set("cherry");
			}
			if(s.equals("krishna")) {
				System.out.println("adding pawan after krishna");
				itr1.add("pawan");
			}
			System.out.println(s);
		}
		
			//printing in backword direction
		System.out.println("printing elements in backword direction");
		while(itr1.hasPrevious()) {
			System.out.println("next Index :"+itr1.previousIndex());
			String s=itr1.previous();
			System.out.println("  Element : "+s);
		}
		
	}

}
