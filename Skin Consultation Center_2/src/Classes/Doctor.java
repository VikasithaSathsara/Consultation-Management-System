package Classes;


import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Doctor extends Person implements Serializable {


    private static final long serialVersionUID = 2L;

    private String medicalLicenceNumber;
    private String specialization;

    public Doctor(){
        WestminsterSkinConsultationManager.setAvailableDoctors();
    }

    public Doctor(String firstName, String surName,String address,Date DOB, String mobileNumber) {
        super(firstName, surName,address, DOB, mobileNumber);
        WestminsterSkinConsultationManager.setAvailableDoctors();
    }


    public String getMedicalLicenceNumber() {
        return medicalLicenceNumber;
    }

    public void setMedicalLicenceNumber(String medicalLicenceNumber) {
        this.medicalLicenceNumber = medicalLicenceNumber;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public static Doctor findSelectedDoctors(String doctorName){
        if(WestminsterSkinConsultationManager.doctorList != null){
            for (int i = 0; i < WestminsterSkinConsultationManager.doctorList.length; i++) {
                String doctorFullName = WestminsterSkinConsultationManager.doctorList[i].getFirstName() + " " +
                        WestminsterSkinConsultationManager.doctorList[i].getSurName();

                if(doctorName.equals(doctorFullName)){
                    return WestminsterSkinConsultationManager.doctorList[i];

                }
            }
        }
        return null;
    }

    public static Doctor randomlyAssignDoctor(Date date, String time){
        for (int i=0;i<10;i++){
            Doctor[] doctor = WestminsterSkinConsultationManager.doctorList;
            if (doctor==null) continue;
            if (checkDoctorAvailable(date, time, doctor[i])) return doctor[i];
        }
        return null;
    }

    public static boolean checkDoctorAvailable(Date date, String time, Doctor doctor){
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        for (Consultation c :
                Consultation.getConsultationArrayList()) {
            if (c.getDoctor().medicalLicenceNumber.equals(doctor.medicalLicenceNumber)){
                if (format.format(c.getDate()).equals(format.format(date))) {
                    if (c.getTime().equals(time)) return false;
                }
            }
        }
        return true;
    }



    @Override
    public String toString() {
        return super.toString() +
                "Medical LicenceNumber = " + medicalLicenceNumber + "\n" +
                "Specialization = " + specialization + "\n";
    }
}
