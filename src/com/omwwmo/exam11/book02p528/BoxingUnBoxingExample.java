package com.omwwmo.exam11.book02p528;

public class BoxingUnBoxingExample {
	public static void main(String[] args) {
		Integer obj = 100;
		System.out.println("value: " + obj.intValue());
		
		int value = obj;
		System.out.println("value: " + value);
		
		int result = obj + 100;
		System.out.println("result: " + result);
	}
}
