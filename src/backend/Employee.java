package backend;

import java.math.BigDecimal;
import java.util.Date;

public class Employee extends Person {
    private double salary;
    private String department;

    // Constructor
    public Employee(int id, String firstName, String lastName, String gender, String phoneNumber, String email, Date birthday,
                    double salary, String department) {
        super(id, firstName, lastName, gender, phoneNumber, email, birthday);
        this.salary = salary;
        this.department = department;
    }

    // Getters and Setters
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
               "Department: " + department + "\n" +
               "Salary: " + salary;
    }
}
