package com.examplepartialclasses;

class Engine {
	String engineType;
	
	public Engine(String engineType) {
		this.engineType = engineType;
	}
	
	void start() {
		System.out.println("The engine " + engineType + " is started.");
	}
}

class Car {
	String model;
	int year;
	Engine engine;
	
	// composition
	public Car(String model, int year, String typeOfEngine) {
		this.model = model;
		this.year = year;
		this.engine = new Engine(typeOfEngine);
	}
	
	void start() {
		this.engine.start();
		System.out.println("The " + model + " is running");
	}
}
// Dependent on each other
public class CompositionMain {
	public static void main(String[] args) {
		Car car = new Car("BMW", 2015, "V");
		System.out.println(car.model);
		System.out.println(car.year);
		
		// engine is inside the car. so without car, engine does not exists.
		System.out.println(car.engine.engineType);	
		
		car.start();
	}
}
