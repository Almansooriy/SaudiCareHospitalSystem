package backend;

import java.util.Date;

public class Patient extends Person {
    private String insurance;
    private String insuranceId;
    private String username;
    private String password;

    private Date dob; // Keep dob as Date (not String)

    // Constructor to initialize the patient details
    public Patient(int id, String firstName, String lastName, String gender, String phoneNumber, String email, 
                   Date dob, String insurance, String insuranceId , String username,
    String password)
 {
        // Pass the Date object directly to the Person constructor (no need to convert to String)
        super(id, firstName, lastName, gender, phoneNumber, email, dob); // Pass dob as Date
        this.insurance = insurance;
        this.insuranceId = insuranceId;
        this.dob = dob;
    }

   

    // Getter for Patient ID (inherited from Person class)
    public int getPatientId() {
        return super.getPersonID();
    }

    // Getter for First Name (inherited from Person class)
    public String getFname() {
        return super.getFName();
    }

    // Getter for Last Name (inherited from Person class)
    public String getLname() {
        return super.getLName();
    }

    // Getter for Gender (inherited from Person class)
    public String getGender() {
        return super.getGender();
    }

    // Getter for Date of Birth
    public Date getDob() {
        return dob;
    }

    // Getter for Phone Number (inherited from Person class)
    public String getPhoneNo() {
        return super.getPhoneNo();
    }

    // Getter for Email (inherited from Person class)
    public String getEmail() {
        return super.getEmail();
    }

    // Getter for Insurance
    public String getInsurance() {
        return insurance;
    }

    // Getter for Insurance ID
    public String getInsuranceId() {
        return insuranceId;
    }

    // Optional: Overriding toString method to display Patient details
    @Override
    public String toString() {
        return super.toString() + "\n" +
               "Insurance: " + insurance + "\n" +
               "Insurance ID: " + insuranceId;
    }
}
    