package com.omwwmo.exam12.book02p625;

public class DaemonExample {
	public static void main(String[] args) {
		AutoSaveThread autoSavedThread = new AutoSaveThread();
		autoSavedThread.setDaemon(true);
		autoSavedThread.start();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO: handle exception
		}
		
		System.out.println("메인 스레드 종료");
	}
}
