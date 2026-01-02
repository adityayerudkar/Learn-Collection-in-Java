package com.learnCollections;

public class Employee {

	int empId;
	String empName;
	long empSalary;
	String empAddress;
	
	public Employee(){
		
	}

	public Employee(int empId, String empName, long empSalary, String empAddress) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
		this.empAddress = empAddress;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public long getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(long empSalary) {
		this.empSalary = empSalary;
	}

	public String getEmpAddress() {
		return empAddress;
	}

	public void setEmpAddress(String empAddress) {
		this.empAddress = empAddress;
	}	
	@Override
	public boolean equals(Object obj) {
		
		if(this == obj)
			return true;
		
		if(obj == null) 
		   return false;
		
		if(getClass() != obj.getClass())
			return false;
		
		Employee e = (Employee)obj;
		
		if(this.getEmpId() != e.getEmpId())
			return false;
		
		if(this.getEmpSalary() != e.getEmpSalary())
			return false;
		
		if(this.getEmpName() == null) {
			if(e.getEmpName() != null)
				return false;
		}
		else if(!this.getEmpName().equals(e.getEmpName()))
			return false;
		
		if(this.getEmpAddress() == null) {
			if(e.getEmpAddress() != null)
				return false;
		}
		else if(!this.getEmpAddress().equals(e.getEmpAddress()))
			return false;
		
		return true;
				
	}
	
	public int hashCode() {
		int result =1;
		result = 31 * result + getEmpId();
	//	result = 31 * result + getEmpSalary();
		result =  31 *  result + (getEmpName() == null ? 0: getEmpName().hashCode());
		result = 31  * result + (getEmpAddress()== null ? 0: getEmpAddress().hashCode());
		
		return result;
	}
	
	
}
