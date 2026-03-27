package com.omwwmo.exam05.step02;

public class Truck extends Car {
	
//	public Truck() {
//		super();
//	}
	
	public Truck(String manufacturer) {
		super(manufacturer);
		// TODO Auto-generated constructor stub
	}
	
	public void connectTrailer() {
		System.out.println("트레일러 연결");
	}
	

	public void disconnectTrailer() {
		System.out.println("트레일러 해제");
	}
}
