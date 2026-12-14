package GUI;

import Classes.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BookConsultation extends JFrame implements ActionListener {

    JButton confirmBookingBtn, backBtn, selectImageBtn;
    JTextField firstNameField, surNameField, DOBField, addressField,mobileNumberField,notesField,bookingDateField;

    String image;
    JComboBox<String> doctorsDropDown,timeSlotsDropDown;


    public BookConsultation() {
        JPanel panel = new JPanel();

        add(panel);
        panel.setBackground(Color.BLACK);

        JLabel registrationForm = new JLabel("Registration Form",SwingConstants.CENTER);
        registrationForm.setForeground(Color.WHITE);
        registrationForm.setFont(new Font("Arial",Font.BOLD | Font.ITALIC,14));

        JLabel firstNameLbl = new JLabel("First Name");
        firstNameLbl.setForeground(Color.WHITE);
        JLabel surNameLbl = new JLabel("Sur Name");
        surNameLbl.setForeground(Color.WHITE);
        JLabel DOBLbl = new JLabel("Date of Birth (dd/mm/yyyy)");
        DOBLbl.setForeground(Color.WHITE);
        JLabel addressLbl = new JLabel("Address");
        addressLbl.setForeground(Color.WHITE);
        JLabel mobileNumberLbl = new JLabel("Mobile Number");
        mobileNumberLbl.setForeground(Color.WHITE);
        JLabel notesLbl = new JLabel("Notes");
        notesLbl.setForeground(Color.WHITE);
        JLabel doctorListLbl = new JLabel("Select a Doctor");
        doctorListLbl.setForeground(Color.WHITE);
        JLabel bookingDateLbl = new JLabel("Booking date (dd/mm/yyyy)");
        bookingDateLbl.setForeground(Color.WHITE);
        JLabel timeSlotLbl = new JLabel("Time Slot");
        timeSlotLbl.setForeground(Color.WHITE);

        firstNameField = new JTextField(15);
        surNameField = new JTextField();
        DOBField = new JTextField();
        addressField = new JTextField();
        mobileNumberField = new JTextField();
        notesField = new JTextField();
        bookingDateField = new JTextField();

        String[] doctorList = new String[WestminsterSkinConsultationManager.getAvailableDoctors()];

        Doctor[] d = WestminsterSkinConsultationManager.doctorList;
        for (int i=0;i< d.length;i++) {
            if (d[i] !=null) {
                doctorList[i] = d[i].getFirstName() + " " + d[i].getSurName();
            }
        }

        String[] timeslots = new String[] {"9 a.m - 10 a.m","10 a.m - 11 a.m", "1 p.m - 2 p.m", "3 p.m - 4 p.m","5 p.m - 6 p.m"};

        doctorsDropDown = new JComboBox<>(doctorList);
        timeSlotsDropDown = new JComboBox<>(timeslots);

        confirmBookingBtn = new JButton("Confirm Booking");
        confirmBookingBtn.setBackground(Color.WHITE);
        backBtn = new JButton("Back");
        backBtn.setBackground(Color.WHITE);
        selectImageBtn = new JButton("Select Image");
        selectImageBtn.setBackground(Color.WHITE);

        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(30,20,20,20);
        gbc.gridwidth = 3;
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(registrationForm,gbc);

        gbc.insets = new Insets(0,20,10,0);
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(firstNameLbl,gbc);

        gbc.gridy = 2;
        panel.add(surNameLbl,gbc);

        gbc.gridy = 3;
        panel.add(DOBLbl,gbc);

        gbc.gridy = 4;
        panel.add(addressLbl,gbc);

        gbc.gridy = 5;
        panel.add(mobileNumberLbl,gbc);

        gbc.gridy = 6;
        panel.add(notesLbl,gbc);

        gbc.gridy = 7;
        panel.add(doctorListLbl,gbc);

        gbc.gridy = 8;
        panel.add(bookingDateLbl,gbc);

        gbc.gridy = 9;
        panel.add(timeSlotLbl,gbc);

        gbc.insets = new Insets(0,30,10,20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(firstNameField,gbc);

        gbc.gridy = 2;
        panel.add(surNameField,gbc);

        gbc.gridy = 3;
        panel.add(DOBField,gbc);

        gbc.gridy = 4;
        panel.add(addressField,gbc);

        gbc.gridy = 5;
        panel.add(mobileNumberField,gbc);

        gbc.gridy = 6;
        panel.add(notesField,gbc);

        gbc.gridy = 7;
        panel.add(doctorsDropDown,gbc);

        gbc.gridy = 8;
        panel.add(bookingDateField,gbc);

        gbc.gridy = 9;
        panel.add(timeSlotsDropDown,gbc);

        gbc.insets = new Insets(10,40,20,40);
        gbc.gridy = 10;
        panel.add(selectImageBtn,gbc);

        gbc.insets = new Insets(30,30,20,0);
        gbc.gridx = 0;
        gbc.gridy = 11;
        panel.add(confirmBookingBtn,gbc);

        gbc.insets = new Insets(30,10,20,20);
        gbc.gridx = 1;
        panel.add(backBtn,gbc);

        setUndecorated(true);
        setLocation(450,60);
        pack();
        setVisible(true);

        confirmBookingBtn.addActionListener(this);
        backBtn.addActionListener(this);
        selectImageBtn.addActionListener(this);


    }

   public void uploadImage(){

       JFileChooser jfc = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());

       jfc.removeChoosableFileFilter(jfc.getAcceptAllFileFilter());
       jfc.setDialogTitle("My Directory");
       FileNameExtensionFilter filter = new FileNameExtensionFilter(
               "Image files", ImageIO.getReaderFileSuffixes());
       jfc.addChoosableFileFilter(filter);
       // jfc.setMultiSelectionEnabled(true);
       //jfc.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);

       int returnValue = jfc.showOpenDialog(null);
       if (returnValue == JFileChooser.APPROVE_OPTION) {
           File files = jfc.getSelectedFile();
           image = files.getAbsolutePath();

       }
   }


   public boolean confirmBooking(){

        boolean isAdded = false;

       String firstName = this.firstNameField.getText();
       String surName = this.surNameField.getText();
       String DOB = DOBField.getText();
       String mobileNumber = mobileNumberField.getText();
       String address = this.addressField.getText();
       String notes = this.notesField.getText();
       String date = bookingDateField.getText();
       String doctorFullName = (String) doctorsDropDown.getSelectedItem();
       String time = (String) timeSlotsDropDown.getSelectedItem();
       String imageSelected = image;


       if(Person.checkName(firstName,surName)){
           if(Person.checkDOB(DOB) != null){
               if(Person.checkAddress(address)){
                   if (Person.checkMobileNumber(mobileNumber)){
                       Date bookedDate = Consultation.checkBookingDate(date);
                       if(bookedDate != null){
                           Doctor doctor = Doctor.findSelectedDoctors(doctorFullName);

                           boolean doc1 = Doctor.checkDoctorAvailable(bookedDate, time, doctor);
                           if (!doc1) {
                               JOptionPane.showMessageDialog(this,"Doctor is not available at that time");
                               doctor = Doctor.randomlyAssignDoctor(bookedDate, time);
                               if (doctor!=null) {
                                   JOptionPane.showMessageDialog(this,
                                           "Dr." + doctor.getFirstName() + " is randomly added");
                               }
                           }
                           if (doctor!=null){
                               Patient ifAvailablePatient = Patient.findPatient(firstName, surName);

                               Consultation newConsultation;

                               if (ifAvailablePatient == null) {
                                   newConsultation = new Consultation(firstName, surName, Patient.checkDOB(DOB), address,
                                           mobileNumber, doctor, notes,
                                           Consultation.checkBookingDate(date), imageSelected);
                               } else {
                                   newConsultation = new Consultation(ifAvailablePatient, doctor, notes, imageSelected, Consultation.checkBookingDate(date));

                               }
                               System.out.println(newConsultation);
                               newConsultation.setTime(time);
                               System.out.println("assigned = " + newConsultation.getTime());

                               System.out.println("Patient ID : " + newConsultation.getPatient().getPatientID());
                               System.out.println("Consultation ID : " + newConsultation.getConsultationID());

                               isAdded = true;
                           }else {
                               JOptionPane.showMessageDialog(this,"All doctors are busy");
                           }

                       } else if (Consultation.checkBookingDate(date) == null) {
                           JOptionPane.showMessageDialog(this,"Enter the Booking date");

                       }

                   } else if (!Person.checkMobileNumber(mobileNumber)) {
                       JOptionPane.showMessageDialog(this,"Enter a valid mobile Number");

                   }

               } else if (!Person.checkAddress(address)) {
                   JOptionPane.showMessageDialog(this,"Fill the Address Field");

               }

           } else if(Person.checkDOB(DOB) == null){
               JOptionPane.showMessageDialog(this,"Enter the Date in correct format");
           }

       }else if (!Person.checkName(firstName,surName)){
           JOptionPane.showMessageDialog(this,"This Fields cannot be Empty");
       }


       return isAdded;
   }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == confirmBookingBtn){
            boolean isAdded = confirmBooking();
            if(isAdded){
                JOptionPane.showMessageDialog(this,"Booking Confirmed");
                this.dispose();
                new Home();

            }

        }else if(e.getSource() == backBtn) {
            this.dispose();
            new Home();

        }else if(e.getSource() == selectImageBtn) {
            this.uploadImage();

        }
    }

    public boolean isAvailable(Doctor doctor){
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

        for (Consultation c :
                Consultation.getConsultationArrayList()) {
            Date date;
            try {
                date = formatter.parse(bookingDateField.getText());
            } catch (ParseException e) {

                throw new RuntimeException(e);
            }
            if (c.getDate() == null){
                continue;
            }
            if (c.getDate().equals(date) && c.getTime().equals(timeSlotsDropDown.getSelectedItem())) {

                return false;
            }
        }

        return true;
    }

}
