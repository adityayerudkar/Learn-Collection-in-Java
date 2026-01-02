package com.learnCollections;

import java.util.TreeSet;

public class TreeSetCarDemo {

	public static void main(String[] args) {
		
		Car ca1 = new Car(1,"Audi",900000);
		Car ca2 = new Car(2,"BMW",100000);
		Car ca3 = new Car(3,"Ford",600000);
		
		CarComparator idComparator = new CarComparator();
		TreeSet ts = new TreeSet(idComparator);
		ts.add(ca1);
		ts.add(ca2);
		ts.add(ca3);
		System.out.println(ts);
		
	}
}
