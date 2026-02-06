package com.examplevirtualfunction;

// In java, Virtual function is a method declared in the base class which is override by the sub class with same method name but with specific implementation.
// All non-static methods are virtual methods except final, static and private methods.
// Using virtual functions, programmers can achieve run time polymorphism
// Method overriding
// It allows the correct method to be called based on the object's type at runtime
class Shapes {
	// Virtual method in the base class
	int findAreaOfShape() {
		return 0;
	}
}

class Square extends Shapes {
	int side;

	// constructor to initialize the object
	public Square(int s) {
		this.side = s;
	}

	// overriding a virtual method to the subclass
	// same method with specific implementation
	@Override
	int findAreaOfShape() {
		return side * side;
	}
}

class Circle extends Shapes {
	int radius;

	public Circle(int r) {
		this.radius = r;
	}

	@Override
	int findAreaOfShape() {
		return (int) Math.PI * radius * radius;
	}
}

class Rectangle extends Shapes {
	int length;
	int breadth;

	public Rectangle(int l, int b) {
		this.length = l;
		this.breadth = b;
	}

	@Override
	int findAreaOfShape() {
		return length * breadth;
	}
}

public class VirtualFunction {
	public static void main(String[] args) {
		Shapes s2 = new Square(5);
		Shapes s3 = new Circle(8);
		Shapes s4 = new Rectangle(5, 10);
		// Eg: Shapes s2 = new Square(5); Shapes is declare type, s2 is reference,
		// Square is object type.

		System.out.println("Area of the square : " + s2.findAreaOfShape());
		System.out.println("Area of the circle : " + s3.findAreaOfShape());
		System.out.println("Area of the rectangle : " + s4.findAreaOfShape());
	}
}
