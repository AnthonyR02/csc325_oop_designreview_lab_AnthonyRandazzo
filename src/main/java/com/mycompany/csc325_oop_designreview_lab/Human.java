
package com.mycompany.csc325_oop_designreview_lab;

/**
 * Human class - Base class representing a human being
 * This is the parent class for Student, Freshman, and Senior
 *
 * @author MoaathAlrajab
 */
public class Human {
	// Private fields for encapsulation
	private String name;
	private int age;

	/**
	 * Constructor for Human class
	 * @param name The name of the human
	 * @param age The age of the human
	 */
	public Human(String name, int age) {
		this.name = name;
		this.age = age;
	}

	/**
	 * Getter for name
	 * @return The name of the human
	 */
	public String getName() {
		return name;
	}

	/**
	 * Setter for name
	 * @param name The new name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Getter for age
	 * @return The age of the human
	 */
	public int getAge() {
		return age;
	}

	/**
	 * Setter for age
	 * @param age The new age to set
	 */
	public void setAge(int age) {
		this.age = age;
	}

	/**
	 * Returns address of the human (placeholder implementation)
	 * @return A string representing the address
	 */
	public String getAddress() {
		return "Address not specified";
	}

	/**
	 * Sets the address of the human (placeholder implementation)
	 * @param address The address to set
	 */
	public void setAddress(String address) {
		// Implementation can be added if needed
	}
}