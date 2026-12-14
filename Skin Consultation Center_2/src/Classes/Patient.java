package Classes;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Patient extends Person implements Serializable {


    private static final long serialVersionUID = 3L;

    private long patientID;

    private static ArrayList<Patient> existingPatients = new ArrayList<>();

    public long getPatientID() {
        return patientID;
    }

    public void setPatientID() {
        this.patientID = existingPatients.size() + 1;
    }

    public static ArrayList<Patient> getExistingPatients() {
        return existingPatients;
    }

    public Patient(String firstName, String surName, Date dateOfBirth, String address, String mobileNumber) {
        super(firstName,surName,address,dateOfBirth,mobileNumber);
        setPatientID();
    }

    @Override
    public String toString() {
        return super.toString() +
                "Patient ID = " + patientID + "\n";
    }

    public static Patient findPatient(String firstName,String surName){
        for (Patient existingPatient : existingPatients) {
            if (existingPatient.getFirstName().equalsIgnoreCase(firstName) && existingPatient.getSurName().equalsIgnoreCase(surName)) {
                return existingPatient;
            }
        }
        return null;


    }

}
