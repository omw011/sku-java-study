package com.omwwmo.exam07.step07;

public class SUV {
	private Engine engine;

	public SUV(Engine engine) {
		super();
		this.engine = engine;
	}
	
	public void drive() {
		engine.runEngine();
	}
}
