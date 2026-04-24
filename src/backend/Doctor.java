package backend;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;

public class Doctor extends Employee {

    private String specialization;
    private String workShift;

    public Doctor(int id, String firstName, String lastName, String gender, String phoneNumber, String email, Date birthday,
            double salary, String specialization, String workShift) {
        super(id, firstName, lastName, gender, phoneNumber, email, birthday, salary,null);
        this.specialization = specialization;
        this.workShift = workShift;
    }

    // Getter and Setter
    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getWorkShift() {
        return workShift;
    }

    public void setWorkShift(String workShift) {
        this.workShift = workShift;
    }

    // Re-exposed Getters and Setters from Parent Classes
    // From Person
    public int getDoctorId() {
        return super.getPersonID();
    }

    public String getFName() {
        return super.getFName();
    }

    public String getLName() {
        return super.getLName();
    }

    public String getGender() {
        return super.getGender();
    }

    public String getPhoneNo() {
        return super.getPhoneNo();
    }

    public String getEmail() {
        return super.getEmail();
    }

    @Override
    public Date getBDate() {
        return super.getBDate();
    }

    // From Employee
    public double getSalary() {
        return super.getSalary();
    }

    public String getDepartment() {
        return super.getDepartment();
    }

    public void setDepartment(String department) {
        super.setDepartment(department);
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + "\n"
                + "Specialization: " + specialization + "\n"
                + "Work Shift: " + workShift;
    }

    

    

}
