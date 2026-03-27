package com.omwwmo.exam13.step02;

public class PiggyExam {
	public static void main(String[] args) {
		GenericPiggyBank<Integer> intPiggy = new GenericPiggyBank<Integer>();
		intPiggy.setMoney(1000);
		int i = intPiggy.getMoney();
		System.out.println(i);
		
		GenericPiggyBank<Double> doublePiggy = new GenericPiggyBank<Double>();
		doublePiggy.setMoney(12.77);
		double d = doublePiggy.getMoney();
		System.out.println(d);
		
		GenericPiggyBank<Apple> applePiggy = new GenericPiggyBank<Apple>();
		applePiggy.setMoney(new Apple());
		Apple a = applePiggy.getMoney();
		System.out.println(a);
	}
}
