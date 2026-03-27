package com.omwwmo.exam17.step07;

public class SingletonExam {
	public static void main(String[] args) {
		Singleton hello = Singleton.INSTANCE;
		hello.sayHello();	
	}
}
