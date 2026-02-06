package com.examplesealedclass;

// Sealed Classes or Interfaces is used to restricting the other classes or interfaces from extending or implementing them.
// To restrict inheritance we use final keyword - This keyword does not allows any class to inherit them but in a specific situation we want some classes to inherit the specific classes.
// For that we use sealed classes and interfaces.
// To achieve this we have to know about final, sealed and non-sealed
// final - cannot be extended
// non-sealed - anyone can extend 
// sealed - extended by its permitted subclasses
// final keyword is not allowed to use with interfaces.

// here sealed keyword is used to mention the sealed class which means it extended by only permitted subclasses.
sealed class SealedClassesExample permits B, C {
	void introduce() {
		System.out.println("Hii this is SealedClass");
	}
}

// class A extends SealedClassesExample {} it gives Error: because to extend SealedClassesExample only B and C are permitted not A.

final class B extends SealedClassesExample {
	// this class cannot be extended by anyone because it is final
	void introduce() {
		System.out.println("Hii this is B.");
	}
}

non-sealed class C extends SealedClassesExample {
	// this class can extend by anyone
	void introduce() {
		System.out.println("Hii this is C.");
	}
}

class D extends C {
	// D inherits C because it is non-sealed
	void introduce() {
		System.out.println("Hii this is D.");
	}
}

public class SealedClassesExampleMain{
	public static void main(String[] args) {
		// creating instance
		SealedClassesExample obj1 = new B();
		SealedClassesExample obj2 = new C();
		C obj3 = new D();
		
		obj1.introduce();
		obj2.introduce();
		obj3.introduce();
	}
}
