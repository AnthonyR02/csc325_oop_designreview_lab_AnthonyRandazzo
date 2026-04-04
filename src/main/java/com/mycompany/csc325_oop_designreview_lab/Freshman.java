
package com.mycompany.csc325_oop_designreview_lab;

/**
 * Freshman class - Represents a freshman student
 * Inherits from Student class and adds credits field
 * Freshmen typically have fewer credits than seniors
 *
 */
// ToDo 7: Create two classes for Freshman and Senior - COMPLETED (Freshman)
public class Freshman extends Student {

    private int credits;  // Number of credits the freshman has earned

    /**
     * Constructor for Freshman class
     * @param name The name of the freshman
     * @param age The age of the freshman
     * @param credits The number of credits earned
     */
    public Freshman(String name, int age, int credits) {
        super(name, age);  // Call Student constructor
        this.credits = credits;
    }

    /**
     * Getter for credits
     * @return The number of credits
     */
    public int getCredits() {
        return credits;
    }

    /**
     * Setter for credits
     * @param credits The number of credits to set
     */
    public void setCredits(int credits) {
        this.credits = credits;
    }

    /**
     * Returns a string representation of the Freshman
     * @return String containing freshman information including credits
     */
    // ToDo 10: Add a toString method for the Freshman class - COMPLETED
    @Override
    public String toString() {
        return "Freshman{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", gpa=" + getGpa() +
                ", credits=" + credits +
                '}';
    }
}