package backend;

import java.math.BigDecimal;
import java.sql.Date;

public class Admin extends Employee {

    // Extra admin-specific variables
    private int adminId;
    private String fname;
    private String lname;
    private String gender;
    private String phoneNo;
    private Date birthDate;
    private String email;
    private String username;
    private String department;
    private double salary;

    // Constructor
    public Admin(int adminId, String fname, String lname, String gender, String phoneNo,
                 Date birthDate, String email, String username, String department, double salary) {
        super(adminId, fname, lname, gender, phoneNo, email, birthDate, salary, department);
        this.adminId = adminId;
        this.fname = fname;
        this.lname = lname;
        this.gender = gender;
        this.phoneNo = phoneNo;
        this.birthDate = birthDate;
        this.email = email;
        this.username = username;
        this.department = department;
        this.salary = salary;
    }

    

    // Getters and Setters
    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getId() {
    return adminId;    }
}
