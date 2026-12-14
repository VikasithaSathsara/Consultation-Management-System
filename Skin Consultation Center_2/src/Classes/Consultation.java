package Classes;

import javax.swing.*;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Consultation implements Serializable {


    private static final long serialVersionUID = 1L;

    private long consultationID;
    private String notes;
    private double totalCost;
    private Date date;
    private Doctor doctor;
    private Patient patient;
    private String time;
    private String image;

    static ArrayList<Consultation> consultationArrayList = new ArrayList<>();

    public static ArrayList<Consultation> getConsultationArrayList() {
        return consultationArrayList;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public long getConsultationID() {
        return consultationID;
    }

    public void setConsultationID() {
        this.consultationID = consultationArrayList.size() + 1;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Consultation(String firstName, String surName,
                        Date dateOfBirth, String address,
                        String mobileNumber,
                        Doctor doctor, String notes,
                        Date bookingDate,String image) {

        this.totalCost = 15.0;
        this.doctor = doctor;
        this.notes = notes;
        this.date = bookingDate;
        this.image = image;

        this.patient = new Patient(firstName, surName, dateOfBirth, address, mobileNumber);

        setConsultationID();
        consultationArrayList.add(this);
        if (!Patient.getExistingPatients().contains(patient))
            Patient.getExistingPatients().add(patient);
    }

    public Consultation(Patient patient, Doctor doctor, String notes,String image, Date bookingDate) {

        this.patient = patient;
        this.totalCost = 25.0;
        this.doctor = doctor;
        this.notes = notes;
        this.image = image;
        this.date = bookingDate;

        setConsultationID();
        consultationArrayList.add(this);

    }

    public static Date checkBookingDate(String date) {

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        try {
            return formatter.parse(date);

        } catch (ParseException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return
                ".......Doctor......" + "\n" +
                doctor.toString() + "\n" + "\n" +
                ".......Patient......" + "\n" +
                patient.toString() + "\n" +
                "Notes = " + notes + "\n" +
                "Total Cost = " + totalCost +"\n" +
                "Date = " + date + "\n" +
                "Image Uploaded = " + image + "\n" +
                "Time = "+ time +"\n";

    }

    public static Consultation findConsultation(long patientID,long consultationID){
        for (Consultation consultation : consultationArrayList) {
            if (consultation.patient.getPatientID() == patientID && consultation.consultationID == consultationID) {
                return consultation;
            }
        }

        JOptionPane.showMessageDialog(null,"No consultation reserved for this Patient");
        return null;

    }

    public static void serialization() {
        try {
            //https://www.w3schools.blog/serialization-deserialization-in-java

            FileOutputStream fos = new FileOutputStream("Consultation.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            for (Consultation c : consultationArrayList) {
                oos.writeObject(c);
            }
            oos.close();
            fos.close();

            System.out.println("Serialized data is saved in " + "Consultation.txt");
        } catch (IOException e) {
            System.out.println(e);
        }

    }

        public static void DeSerialization() {
            try {
                FileInputStream fis = new FileInputStream("Consultation.txt");
                ObjectInputStream ois = new ObjectInputStream(fis);

                while (true) {
                    try {
                        Consultation c = (Consultation) ois.readObject();
                        consultationArrayList.add(c);
                    } catch (EOFException e) {
                        break;
                    }

                }
                ois.close();
                fis.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }



