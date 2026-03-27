package com.omwwmo.exam06.step02;

public class CarExam {
	public static void main(String[] args) {
		Car car = new Car("현대");
		Car mustang = new Convertible("포드", "yellow");
		Car truck = new Truck("현대");
		
		System.out.println(mustang.getManufacturer());
		System.out.println(truck.getManufacturer());
		
//		mustang.openRoof();
//		truck.connectTrailer();
		
		mustang.drive();
		truck.drive();
		
		Convertible myCar = (Convertible)mustang;
		Truck myTruck = (Truck)truck;
		
		myCar.openRoof();
		myTruck.connectTrailer();
		
//		Truck t = (Truck)mustang;
//		t.connectTrailer();
		
		if (mustang instanceof Truck) {
			Truck t = (Truck)mustang;
			t.connectTrailer();
		}
	}
}
