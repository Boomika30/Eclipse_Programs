package com.examplevirtualfunction;

// pure virtual function using abstract class and abstract methods, interfaces.
abstract class Vehicle {
	abstract void ModeOfTransportation();
}

class Train extends Vehicle {

	@Override
	void ModeOfTransportation() {
		System.out.println("My mode of transportation is Train through a track");
	}
}

class Ship extends Vehicle {

	@Override
	void ModeOfTransportation() {
		System.out.println("My mode of transporation is Ship through a ocean");
	}
}

class Auto extends Vehicle {

	@Override
	void ModeOfTransportation() {
		System.out.println("My mode of transportation is Auto through a road");
	}
}

class Aeroplane extends Vehicle {

	@Override
	void ModeOfTransportation() {
		System.out.println("My mode of transportation is Aeroplane through a sky");
	}
}

public class PureVirtualFunction {
	public static void main(String[] args) {
		Vehicle v1 = new Train();
		Vehicle v2 = new Ship();
		Vehicle v3 = new Auto();
		Vehicle v4 = new Aeroplane();
		
		v1.ModeOfTransportation();
		v2.ModeOfTransportation();
		v3.ModeOfTransportation();
		v4.ModeOfTransportation();
	}
}
