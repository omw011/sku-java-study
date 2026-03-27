package com.omwwmo.exam12.step04;

public class VendingMachine {
	private String order;
	private static String key = "hello";

	public String getOrder() {
		return order;
	}

	public void setOrder(String order) {
		synchronized(key) {
			this.order = order;
			try {
				Thread.sleep(1000);	// 주문처리시간 소요
			} catch (Exception e) {
				// TODO: handle exception
			}
			System.out.println(Thread.currentThread().getName() + " ordered " + getOrder());
	
		}
	}
	

}
