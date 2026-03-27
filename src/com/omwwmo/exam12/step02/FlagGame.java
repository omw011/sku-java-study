package com.omwwmo.exam12.step02;

public class FlagGame {
	public static void main(String[] args) {
		Runnable flagTask = new FlagTask();
		Thread thread = new Thread(flagTask);
		thread.start();
		
		for (int i = 0; i < 10; i++) {
			System.out.println("청기");
			try {
				Thread.sleep(500);	// 0.5초 
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}
}
