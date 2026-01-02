package com.learnCollections;

public class EmployeeTest {
	public static void main(String[] args) {
		   Employee e1 = new Employee(1, "Aditya", 50000, "Bangalore");
		   Employee e2 = new Employee(1, "Aditya", 50000, "Bangalore");
		   Employee e3 = new Employee(2, "Shree", 80000, "Pune");
		   
		   System.out.println("Equals result: " + e1.equals(e2));
		   
		   System.out.println("HashCode e1: "+ e1.hashCode());
		   System.out.println("HashCode e2: "+ e2.hashCode());
		   System.out.println("HashCode e3: "+ e3.hashCode());
		   
		   
		   System.out.println("Reference Check(==): " + (e1 == e2));
		   
	}

}
