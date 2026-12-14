package GUI;

import Classes.Consultation;
import Classes.Person;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.text.SimpleDateFormat;

public class ViewConsultation extends JFrame implements ActionListener {

JButton imageUploaded,back;

Consultation consult;
    public ViewConsultation(Consultation reservedConsultation) {

        this.consult = reservedConsultation;
        System.out.println(consult);
        JPanel panel = new JPanel();

        add(panel);
        panel.setBackground(Color.BLACK);

        JLabel reservedConsultationForm = new JLabel("Reserved Consultations",SwingConstants.CENTER);
        reservedConsultationForm.setFont(new Font("Arial",Font.BOLD | Font.ITALIC,14));
        reservedConsultationForm.setForeground(Color.WHITE);

        JLabel firstNameLbl = new JLabel("First Name : ");
        firstNameLbl.setForeground(Color.WHITE);
        JLabel surNameLbl = new JLabel("Sur Name : ");
        surNameLbl.setForeground(Color.WHITE);
        JLabel DOBLbl = new JLabel("Date of Birth (dd/mm/yyyy) : ");
        DOBLbl.setForeground(Color.WHITE);
        JLabel addressLbl = new JLabel("Address : ");
        addressLbl.setForeground(Color.WHITE);
        JLabel mobileNumberLbl = new JLabel("Mobile Number : ");
        mobileNumberLbl.setForeground(Color.WHITE);
        JLabel notesLbl = new JLabel("Notes : ");
        notesLbl.setForeground(Color.WHITE);
        JLabel reservedDoctorLbl = new JLabel("Reserved Doctor : ");
        reservedDoctorLbl.setForeground(Color.WHITE);
        JLabel reservedDateLbl = new JLabel("Reserved date : ");
        reservedDateLbl.setForeground(Color.WHITE);
        JLabel selectedTimeLbl = new JLabel("Selected Time Slot : ");
        selectedTimeLbl.setForeground(Color.WHITE);
        JLabel totalCostLbl = new JLabel("Total Cost : ");
        totalCostLbl.setForeground(Color.WHITE);

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/YYYY");
        Person person = consult.getPatient();
        String fullName = consult.getDoctor().getFirstName() + " " + consult.getDoctor().getSurName();

        JLabel firstNameInputLbl = new JLabel(person.getFirstName());
        firstNameInputLbl.setForeground(Color.WHITE);
        JLabel surNameInputLbl = new JLabel(person.getSurName());
        surNameInputLbl.setForeground(Color.WHITE);
        JLabel DOBInputLbl = new JLabel(formatter.format(person.getDOB()));
        DOBInputLbl.setForeground(Color.WHITE);
        JLabel addressInputLbl = new JLabel(person.getAddress());
        addressInputLbl.setForeground(Color.WHITE);
        JLabel mobileNumberInputLbl = new JLabel(person.getMobileNumber());
        mobileNumberInputLbl.setForeground(Color.WHITE);
        JLabel notesInputLbl = new JLabel(consult.getNotes());
        notesInputLbl.setForeground(Color.WHITE);
        JLabel reservedDoctorInputLbl = new JLabel(fullName);
        reservedDoctorInputLbl.setForeground(Color.WHITE);
        JLabel reservedDateInputLbl = new JLabel(formatter.format(consult.getDate()));
        reservedDateInputLbl.setForeground(Color.WHITE);
        JLabel selectedTimeInputLbl = new JLabel(consult.getTime());
        selectedTimeInputLbl.setForeground(Color.WHITE);
        //System.out.println(consult.getTime());
        JLabel totalCostDisplayLbl = new JLabel(String.valueOf(consult.getTotalCost()));
        totalCostDisplayLbl.setForeground(Color.WHITE);


        imageUploaded = new JButton("Image Uploaded");

        back = new JButton("Back");
        back.setBackground(Color.WHITE);

        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(30,20,20,20);
        gbc.gridwidth = 3;
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(reservedConsultationForm,gbc);

        gbc.insets = new Insets(0,20,10,0);
        gbc.gridwidth = 1;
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
        panel.add(reservedDoctorLbl,gbc);

        gbc.gridy = 8;
        panel.add(reservedDateLbl,gbc);

        gbc.gridy = 9;
        panel.add(selectedTimeLbl,gbc);

        gbc.gridy = 10;
        panel.add(totalCostLbl,gbc);

////////////////////////////////////////////////////////////////////////////

        gbc.insets = new Insets(0,30,10,20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(firstNameInputLbl,gbc);

        gbc.gridy = 2;
        panel.add(surNameInputLbl,gbc);

        gbc.gridy = 3;
        panel.add(DOBInputLbl,gbc);

        gbc.gridy = 4;
        panel.add(addressInputLbl,gbc);

        gbc.gridy = 5;
        panel.add(mobileNumberInputLbl,gbc);

        gbc.gridy = 6;
        panel.add(notesInputLbl,gbc);

        gbc.gridy = 7;
        panel.add(reservedDoctorInputLbl,gbc);

        gbc.gridy = 8;
        panel.add(reservedDateInputLbl,gbc);

        gbc.gridy = 9;
        panel.add(selectedTimeInputLbl,gbc);

        gbc.gridy = 10;
        panel.add(totalCostDisplayLbl,gbc);

        gbc.insets = new Insets(20,20,20,30);
        gbc.gridy = 11;
        panel.add(imageUploaded,gbc);

        gbc.insets = new Insets(60,20,20,20);
        gbc.gridwidth = 5;
        gbc.gridx = 0;
        gbc.gridy = 12;
        panel.add(back,gbc);

        setUndecorated(true);
        setLocation(500,100);
        pack();
        setVisible(true);


        imageUploaded.addActionListener(this);
        back.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == back){
            this.dispose();
            new PatientAccess();

        } else if (e.getSource() == imageUploaded) {
            try {
                if (consult.getImage()!=null){
                    new ImageUpload(consult.getImage());
                }else JOptionPane.showMessageDialog(this,"No images to show");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

        }
    }
}
