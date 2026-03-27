package com.omwwmo.exam07.step06;

public interface Animal {
	String name = "동물";
	
	public void sound();
	public default void eat() {
		System.out.println("먹다");
	}
}
