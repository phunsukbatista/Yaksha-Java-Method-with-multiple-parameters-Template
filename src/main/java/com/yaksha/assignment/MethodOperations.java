package com.yaksha.assignment;

public class MethodOperations {

	public static void main(String[] args) {

		// Task 1: Calling a Method that Does Not Return Any Value
		displayMessage();

		// Task 2: Calling a Method that Takes a Parameter
		greetPerson("Tom");

		// Task 3: Calling a Method that Takes Multiple Parameters
		addNumbers(5, 7);

		// Task 4: Calling a Method that Performs a Calculation (No Return)
		performCalculation(3, 5);
	}

	// Task 1: A method that does not return anything and just prints a message
	public static void displayMessage() {
		System.out.println("Hello from the method that does not return anything!");
	}

	// Task 2: A method that takes a string as parameter and prints a greeting
	public static void greetPerson(String name) {
		System.out.println("Hello, " + name + "!");
	}

	// Task 3: A method that takes two integers and adds them
	public static void addNumbers(int x, int y) {
		System.out.println("The sum of " + x + " and " + y + " is: " + (x + y));
	}

	// Task 4: A method that performs a calculation (no return type)
	public static void performCalculation(int a, int b) {
		System.out.println("The result of adding " + a + " and " + b + " is: " + (a + b));
	}
}
