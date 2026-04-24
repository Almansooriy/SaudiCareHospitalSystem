package backend;

import java.util.Date;

public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String gender;
    private String phoneNumber;
    private String email;
    private Date birthday;
    private Account account; // Optional Account

    // Constructor
    public Person(int id, String firstName, String lastName, String gender, String phoneNumber, String email, Date birthday) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.birthday = birthday;
    }

    // Getters and Setters
    public int getPersonID() {
        return id;
    }

    public void setPersonID(int id) {
        this.id = id;
    }

    public String getFName() {
        return firstName;
    }

    public void setFName(String firstName) {
        this.firstName = firstName;
    }

    public String getLName() {
        return lastName;
    }

    public void setLName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNo() {
        return phoneNumber;
    }

    public void setPhoneNo(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getBDate() {
        return birthday;
    }

    public void setBDate(Date birthday) {
        this.birthday = birthday;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "Person ID: " + id + "\n" +
               "First Name: " + firstName + "\n" +
               "Last Name: " + lastName + "\n" +
               "Gender: " + gender + "\n" +
               "Phone Number: " + phoneNumber + "\n" +
               "Email: " + email + "\n" +
               "Birthday: " + birthday;
    }
}
