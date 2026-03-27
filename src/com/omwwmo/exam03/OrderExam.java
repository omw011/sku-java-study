package com.omwwmo.exam03;

public class OrderExam {
	public static void main(String[] args) {
		Order order = new Order();
		
		order.setAppetizer("스프");
		order.setMaindish("밥");
		order.setDessert("과일");
		order.setDrink("물");
		order.setTogo(true);
		
		System.out.println("<주문 현황>");
		System.out.println("appetizer: " + order.getAppetizer());
		System.out.println("maindish: " + order.getMaindish());
		System.out.println("dessert: " + order.getDessert());
		System.out.println("drink: " + order.getDrink());
		System.out.println("togo: " + order.isTogo());
		
	}
}
