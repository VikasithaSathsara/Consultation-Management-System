package Classes;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class WestminsterSkinConsultationManager implements SkinConsultationManager {

    private static int maxNumOfDoctors = 10;
    private static int availableDoctors = 0;
    public static Doctor[] doctorList = new Doctor[10];

    static Boolean isLooping = true;

    public int getMaxNumOfDoctors() {
        return maxNumOfDoctors;
    }

    public void setMaxNumOfDoctors(int maxNumOfDoctors) {
        this.maxNumOfDoctors = maxNumOfDoctors;
    }

    public static int getAvailableDoctors() {
        return availableDoctors;
    }

    public static void setAvailableDoctors() {
        int l = availableDoctors;
        availableDoctors = l + 1;
    }


    public Doctor[] getDoctorList() {
        return doctorList;
    }

    public void setDoctorList(Doctor[] doctorList) {
        this.doctorList = doctorList;
    }

    public void menu() throws IOException {

        Scanner input1 = new Scanner(System.in);

        while (isLooping) {
            System.out.println();
            System.out.println("==========================================================");
            System.out.println(" >>>>>>> Welcome to the Skin Consultation Center <<<<<<<  ");
            System.out.println("==========================================================");
            System.out.println("     Doctors Currently Available in the Center : " + getAvailableDoctors());
            System.out.println("==========================================================");
            System.out.println("\t A : Add Doctor to the System ");
            System.out.println("\t D : Delete a Doctor from the System ");
            System.out.println("\t P : Print all the Details ");
            System.out.println("\t S : Save the data into a file ");
            System.out.println("\t Z : Exit ");

            String input = input1.nextLine().toLowerCase(Locale.ROOT);

            switch (input) {
                case "a":
                    addDoctor(input1);
                    break;
                case "d":
                    deleteDoctor(input1);
                    break;
                case "p":
                    printListOfDoctors();
                    break;
                case "s":
                    saveInFile();
                    break;
                case "z":
                    isLooping = false;
                    break;
                default:
                    System.out.println("Invalid input..");
            }
        }
    }

    @Override
    public void addDoctor(Scanner input1) {
        boolean isAdded = false;

        Doctor doctor = new Doctor();
        if (availableDoctors <= maxNumOfDoctors) {
            boolean sName = true;

            while (sName) {
                System.out.print("Enter the Doctor's surname : ");
                String surName = input1.nextLine();

                if (surName.equals("")) {
                    System.out.println("...............Please Enter the Name Again............");
                } else {
                    doctor.setSurName(surName);
                    sName = false;
                }
            }

            boolean fname = true;
            while (fname) {
                System.out.print("Enter the Doctor's first name : ");
                String firstName = input1.nextLine();

                if (firstName.equals("")) {
                    System.out.println("...............Please Enter the Name Again..............");

                } else {
                    doctor.setFirstName(firstName);
                    fname = false;
                }
            }



            while (true) {
                try {
                    System.out.print("Enter the Doctor's DOB (dd/mm/yyyy) : ");
                    String DOB = input1.nextLine();
                    doctor.setDOB(DOB);
                    break;

                } catch (ParseException e) {
                    System.out.println("Wrong input.....try again");
                }
            }


            while (true){
                System.out.print("Enter the Doctor's Mobile Number : ");
                String mobileNumber = input1.nextLine();
                if (Person.checkMobileNumber(mobileNumber)) {
                    doctor.setMobileNumber(mobileNumber);
                    break;
                }else{
                    System.out.println("................Enter a correct Mobile Number.................");
                }

            }

            boolean mLicenNum = true;
            while (mLicenNum) {
                System.out.print("Enter the Doctor's Medical Licence Number : ");
                String medicalLicenceNumber = input1.nextLine();

                if (medicalLicenceNumber.equals("")) {
                    System.out.println("..............Please Enter the Medical Licence Again.............");
                } else {
                    doctor.setMedicalLicenceNumber(medicalLicenceNumber);
                    mLicenNum = false;
                }
            }

            boolean special = true;
            while (special) {
                System.out.print("Enter the Doctor's Specialization : ");
                String specialization = input1.nextLine();

                if (specialization.equals("")) {
                    System.out.println();
                    System.out.println("..................Please Enter the Specialization Again.............");
                } else {
                    doctor.setSpecialization(specialization);
                    special = false;
                }
            }

            for (int i = 0; i < 10; i++) {
                if (doctorList[i] == null) {
                    doctorList[i] = doctor;
                    isAdded = true;
                    System.out.println("\n" + "Doctor added..");
                    break;
                }
            }

        } else {
            System.out.println("Sorry....the Doctor list is full");
        }
        if (!isAdded) availableDoctors--;
    }

    @Override
    public void deleteDoctor(Scanner input1) {
        System.out.print("Enter the Doctor's Medical Licence Number : ");
        String medicalLicenceNumber = input1.nextLine().trim();

        boolean deleted =false;

        for (int i = 0; i < 10; i++) {
            if (doctorList[i]==null) continue;
            if (Objects.equals(medicalLicenceNumber, doctorList[i].getMedicalLicenceNumber())) {
                System.out.println("Doctor Deleted..");
                System.out.println();
                System.out.println("Deleted Doctor's Name " + doctorList[i].getFirstName() + " " +doctorList[i].getSurName());
                doctorList[i] = null;
                availableDoctors--;
                System.out.println("..." + getAvailableDoctors() + " Doctors are available in the Center...");
                deleted = true;
                break;
            }
        }
        if (!deleted){
            System.out.println("No doctor Available for the entered Licence number...");
        }

    }
    @Override
    public boolean printListOfDoctors() {
        ArrayList<Doctor> doctors = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            if (doctorList[i] != null) {
                doctors.add(doctorList[i]);
            }
        }
        int i =0;
        doctors.sort(new DoctorComparator());
        for (Doctor d:doctors){
            System.out.println(d.toString());
            i++;
            System.out.println();
        }
        return i != 0;

    }


    @Override
    public boolean saveInFile() throws IOException {
        FileWriter file = new FileWriter("Doctor List.txt");
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        int j = 0;
        for (int i = 0; i < 10; i++) {
            if (doctorList[i] != null) {
                file.write("Doctor's First Name : " + doctorList[i].getFirstName() + " " + doctorList[i].getSurName() + "\n");
                file.write("Medical Licence Number : " + doctorList[i].getMedicalLicenceNumber() + "\n");
                file.write("Specialization : " + doctorList[i].getSpecialization() + "\n");
                file.write("Date of Birth : " + formatter.format(doctorList[i].getDOB()) + "\n");
                file.write("Mobile Number : " + doctorList[i].getMobileNumber() + "\n" + "\n");
                j++;

            }
        }
        file.write("Data saved Successfully");
        file.close();
        System.out.println("Data saved Successfully");
        return j != 0;

    }

    public static void readFile() {
            try {
                File file = new File("Doctor List.txt");
                Scanner myReader = new Scanner(file);

                int i = 0;
                int j = 0;

                String name = null;
                String surname = null;
                String medicalLicenceNumber = null;
                String specialization = null;
                String DOB  = null;
                String mobileNumber = null;


                while (true) {
                    String details = myReader.nextLine();
                    if(Objects.equals(details, "Data saved Successfully")) break;
                    i++;

                    if (i%6==1){
                        String fullname = details.split(":")[1].trim();
                        name = fullname.split(" ")[0].trim();
                        surname = fullname.split(" ")[1].trim();
                    } else if (i % 6 == 2) {
                        medicalLicenceNumber = details.split(":")[1].trim();
                    } else if (i % 6 == 3) {
                        specialization = details.split(":")[1].trim();
                    } else if (i % 6 == 4) {
                        DOB = details.split(":")[1].trim();
                    } else if (i % 6 == 5) {
                        mobileNumber = details.split(":")[1].trim();
                    } else if (i % 6 == 0) {
                        Doctor doctor = new Doctor();
                        doctor.setFirstName(name);
                        doctor.setSurName(surname);
                        doctor.setMedicalLicenceNumber(medicalLicenceNumber);
                        doctor.setSpecialization(specialization);
                        doctor.setDOB(DOB);
                        doctor.setMobileNumber(mobileNumber);
                        doctorList[j] = doctor;
                        j++;
                    }
                }
                myReader.close();
            } catch (FileNotFoundException e) {
                System.out.println("Something went wrong...");
                e.printStackTrace();
            } catch (ParseException e) {
            }

    }

}
