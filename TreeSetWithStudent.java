package com.learnCollections;

import java.util.TreeSet;

public class TreeSetWithStudent {

	public static void main(String[] args) {
		
		Student std1 = new Student(101,"Ram");
		Student std2 = new Student(102,"Sham");
		Student std3 = new Student(103,"Pandurang");
		
		
		TreeSet ts = new TreeSet();
		ts.add(std1);
		ts.add(std2);
		ts.add(std3);
		
		System.out.println(ts);

	}
}
