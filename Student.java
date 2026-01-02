package com.learnCollections;

public class Student implements Comparable{

	private int rollNo;
	private String Name;
	public Student() {
		super();

	}
	public Student(int rollNo, String name) {
		super();
		this.rollNo = rollNo;
		Name = name;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", Name=" + Name + "]";
	}
	
	@Override
	public int compareTo(Object otherStd) {
		
		Student incomingStd = (Student)otherStd;
		if(this.rollNo > incomingStd.rollNo)
			return 1;
		else if(this.rollNo < incomingStd.rollNo)
			return -1;
		else
			return 0;
		
	}
	
	
	
	
	
	
	
}
