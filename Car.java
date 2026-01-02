package com.learnCollections;

public class Car {

	private int carId;
	private String Name;
	private int Price;
	public Car() {
	
		
	}
	public Car(int carId, String name, int price) {
		super();
		this.carId = carId;
		Name = name;
		Price = price;
	}
	public int getCarId() {
		return carId;
	}
	public void setCarId(int carId) {
		this.carId = carId;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getPrice() {
		return Price;
	}
	public void setPrice(int price) {
		Price = price;
	}
	@Override
	public String toString() {
		return "Car [carId=" + carId + ", Name=" + Name + ", Price=" + Price + "]";
	}
	
	
}
