
package com.mycompany.csc325_oop_designreview_lab;

/**
 * Senior class - Represents a senior student
 * Inherits from Student class and adds credits field
 * Seniors must have a minimum of 85 credits
 *
 */
// ToDo 7: Create two classes for Freshman and Senior - COMPLETED (Senior)
public class Senior extends Student {

    private int credits;  // Number of credits the senior has earned
    private static final int MIN_CREDITS = 85;  // Minimum credits required for senior status

    /**
     * Constructor for Senior class
     * Enforces the minimum credit requirement for seniors
     * @param name The name of the senior
     * @param age The age of the senior
     * @param credits The number of credits earned (must be >= 85)
     */
    // ToDo 8: The senior class should have a minimum of 85 credits - COMPLETED
    public Senior(String name, int age, int credits) {
        super(name, age);  // Call Student constructor

        // Validate that senior has minimum required credits
        if (credits >= MIN_CREDITS) {
            this.credits = credits;
        } else {
            System.out.println("Error: Senior must have at least " + MIN_CREDITS + " credits.");
            System.out.println("Setting credits to minimum requirement.");
            this.credits = MIN_CREDITS;
        }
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
     * Enforces minimum credit requirement
     * @param credits The number of credits to set (must be >= 85)
     */
    public void setCredits(int credits) {
        if (credits >= MIN_CREDITS) {
            this.credits = credits;
        } else {
            System.out.println("Error: Senior must have at least " + MIN_CREDITS + " credits.");
        }
    }

    /**
     * Returns a string representation of the Senior
     * @return String containing senior information including credits
     */
    // ToDo 11: Add a toString method for the Senior class - COMPLETED
    @Override
    public String toString() {
        return "Senior{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", gpa=" + getGpa() +
                ", credits=" + credits +
                '}';
    }
}