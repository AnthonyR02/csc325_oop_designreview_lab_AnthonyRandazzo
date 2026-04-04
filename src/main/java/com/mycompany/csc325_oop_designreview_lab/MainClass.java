/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 * MainClass - Entry point for the OOP Design Review Lab
 * Demonstrates inheritance hierarchy: Human -> Student -> Freshman/Senior
 *
 * @author MoaathAlrajab
 */
// ToDo 13: add comments and explain your code - COMPLETED throughout
public class MainClass {

	public static void main(String[] args) {

		// ToDo 5: Fix the error - COMPLETED
		// ToDo 6: Fix the constructor of the Student class - COMPLETED
		// Changed from Student to Freshman with proper constructor (name, age, credits)

		// Create a Freshman student object
		// Freshman constructor takes: name, age, and credits
		Freshman std1 = new Freshman("James", 20, 12);

		// Create a Senior student object
		// Senior constructor takes: name, age, and credits (must be >= 85)
		Senior std2 = new Senior("John", 30, 90);

		// ToDo 12: Set the gpa of the student using the scanner and user input
		// and then print the output - COMPLETED

		// Create Scanner object to read user input from console
		Scanner scanner = new Scanner(System.in);

		// Prompt user to enter GPA for the Freshman student
		System.out.print("Enter GPA for " + std1.getName() + " (Freshman): ");
		double gpa1 = scanner.nextDouble();  // Read GPA input
		std1.setGpa(gpa1);  // Set the GPA using setter method

		// Prompt user to enter GPA for the Senior student
		System.out.print("Enter GPA for " + std2.getName() + " (Senior): ");
		double gpa2 = scanner.nextDouble();  // Read GPA input
		std2.setGpa(gpa2);  // Set the GPA using setter method

		// Print student information using toString methods
		System.out.println("\n=== Student Information ===");
		System.out.println(std1);  // Calls Freshman's toString() method
		System.out.println(std2);  // Calls Senior's toString() method

		// Close the scanner to prevent resource leak
		scanner.close();

		/*
		 * CODE EXPLANATION:
		 *
		 * 1. Inheritance Hierarchy:
		 *     Human (parent) -> Student (child) -> Freshman/Senior (grandchildren)
		 *     Each subclass inherits fields and methods from its parent
		 *
		 * 2. Encapsulation:
		 *     Private fields (name, age, gpa, credits) with public getters/setters
		 *     Data is protected and accessed through controlled methods
		 *
		 * 3. Polymorphism:
		 *     toString() method is overridden in each subclass
		 *    -Each class provides its own implementation of toString()
		 *
		 * 4. Constructor Chaining:
		 *     Subclass constructors use super() to call parent constructor
		 *     Ensures proper initialization of inherited fields
		 *
		 * 5. Validation:
		 *     GPA is validated to be between 0.0 and 4.0
		 *     Senior credits must be >= 85
		 *
		 * 6. User Input:
		 *     Scanner reads GPA values from user
		 *     Values are set using setter methods with validation
		 */
	}
}