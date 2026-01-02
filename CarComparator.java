package com.learnCollections;

import java.util.Comparator;

public class CarComparator  implements Comparator{

	@Override
	public int compare(Object car1, Object car2) {
		
		Car firstCar = (Car)car1;
		Car secondCar = (Car) car2;
		
		if(firstCar.getCarId() > secondCar.getCarId())
			return 1;
		else if(firstCar.getCarId() < secondCar.getCarId())
			return -1;
		return 0;
	}

	
}
