
package com.mycompany.csc325_oop_designreview_lab;

/**
 * Student class - Represents a student
 * Inherits from Human class and adds student-specific attributes
 *
 * @author MoaathAlrajab
 */
// ToDo 1: Make this class a child of Human - COMPLETED
public class Student extends Human {

    // ToDo 3: Add a field for GPA and create a setter and a getter - COMPLETED
    private double gpa;  // Grade Point Average of the student

    /**
     * Constructor for Student class
     * @param name The name of the student
     * @param age The age of the student
     */
    // ToDo 2: Fix the resulting errors - COMPLETED
    // Added constructor that calls parent constructor using super()
    public Student(String name, int age) {
        super(name, age);  // Call parent (Human) constructor
        this.gpa = 0.0;    // Initialize GPA to 0.0
    }

    /**
     * Getter for GPA
     * @return The GPA of the student
     */
    public double getGpa() {
        return gpa;
    }

    /**
     * Setter for GPA
     * @param gpa The GPA to set (should be between 0.0 and 4.0)
     */
    public void setGpa(double gpa) {
        // Validate GPA is within acceptable range
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA. Must be between 0.0 and 4.0");
        }
    }

    /**
     * Returns a string representation of the Student
     * @return String containing student information
     */
    // ToDo 9: Add a toString method for the Student class - COMPLETED
    @Override
    public String toString() {
        return "Student{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", gpa=" + gpa +
                '}';
    }
}

// ToDo 4: Add comments to your code - COMPLETED