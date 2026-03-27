package com.omwwmo.exam03;

public class Tetragon {
	public int getSquareArea(int x) {
		return x * x;
	}

	public int getSquareArea(int x, int y) {
		return x * y;
	}
	
	public int getSquareArea(int x, double y) {
		return x * (int)y;
	}
	
//	public double getSquareArea(int x, int y) {
//		return (double)(x * y);
//	}
}
