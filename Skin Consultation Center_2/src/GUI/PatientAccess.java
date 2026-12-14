package GUI;

import Classes.Consultation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class PatientAccess extends JFrame implements ActionListener {

JButton ok,back;

JTextField patientIDField,consultationIDField;
    public PatientAccess(){
        JPanel panel = new JPanel();

        add(panel);
        panel.setBackground(Color.BLACK);

        JLabel patientID = new JLabel("Patient ID : ",SwingConstants.LEFT);
        patientID.setForeground(Color.WHITE);
        JLabel consultationID = new JLabel("Consultation ID : ",SwingConstants.LEFT);
        consultationID.setForeground(Color.WHITE);

        patientIDField = new JTextField(10);
        consultationIDField = new JTextField(10);

        ok = new JButton("OK");
        ok.setBackground(Color.WHITE);
        back = new JButton("Back");
        back.setBackground(Color.WHITE);

        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(30,20,5,20);
        gbc.gridx = 0;
        panel.add(patientID,gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(patientIDField,gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(consultationID,gbc);

        gbc.gridx = 1;
        panel.add(consultationIDField,gbc);

        gbc.insets = new Insets(30,20,0,20);
        gbc.fill = GridBagConstraints.VERTICAL;
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(ok,gbc);

        gbc.insets = new Insets(10,20,20,20);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(back,gbc);

        setUndecorated(true);
        setLocation(500,150);
        pack();
        setVisible(true);
        ok.addActionListener(this);
        back.addActionListener(this);


    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == ok){
            if (!Objects.equals(this.patientIDField.getText(), "") && !Objects.equals(this.consultationIDField.getText(), "")){

                String patientID  = this.patientIDField.getText().trim();
                long patientIDLong = Long.parseLong(patientID);

                String consultationID = this.consultationIDField.getText().trim();
                long consultationIDLong = Long.parseLong(consultationID);

                //System.out.println(patientIDLong+" "+consultationIDLong);
                Consultation reservedConsultation = Consultation.findConsultation(patientIDLong,consultationIDLong);
                if(reservedConsultation != null){
                    this.dispose();
                    new ViewConsultation(reservedConsultation);
                }

            } else {
                JOptionPane.showMessageDialog(this," These fields cannot be Empty");
            }


        } else if (e.getSource() == back) {
            this.dispose();
            new Home();
        }
    }
}
