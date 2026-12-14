package GUI;

import Classes.Consultation;
import Classes.WestminsterSkinConsultationManager;
//import com.sun.tools.javac.Main;

import javax.swing.*;
import javax.swing.text.html.Option;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class Home extends JFrame implements ActionListener {

    JButton viewDocButton,bookButton,viewConsltButton, closeButton;
    public Home(){
        JPanel panel = new JPanel();


        add(panel);
        panel.setBackground(Color.BLACK);

        JLabel background = new JLabel();
        background.setSize(400,330);
        Image image = new ImageIcon(Objects.requireNonNull(getClass().getResource("../GUI/image/HomeScreen1.jpg"))).getImage();
        Image imageSize = image.getScaledInstance(background.getWidth(),background.getHeight(),Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(imageSize));


        viewDocButton = new JButton(" View Doctor List");
        viewDocButton.setBackground(Color.BLUE);
        viewDocButton.setForeground(Color.YELLOW);

        bookButton = new JButton("Book Consultation");
        bookButton.setBackground(Color.BLUE);
        bookButton.setForeground(Color.YELLOW);

        viewConsltButton = new JButton("View Consultations");
        viewConsltButton.setBackground(Color.BLUE);
        viewConsltButton.setForeground(Color.YELLOW);

        closeButton = new JButton("Close");
        closeButton.setBackground(Color.BLUE);
        closeButton.setForeground(Color.YELLOW);


        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(0,40,20,10);
        gbc.gridwidth = 8;
        gbc.gridy = 0;
        panel.add(background,gbc);

        gbc.insets = new Insets(0,20,30,0);
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(viewDocButton,gbc);

        gbc.insets = new Insets(0,10,30,10);
        gbc.gridx = 1;
        panel.add(bookButton,gbc);

        gbc.insets = new Insets(0,0,30,20);
        gbc.gridx = 2;
        panel.add(viewConsltButton,gbc);

        gbc.insets = new Insets(0,10,30,10);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(closeButton,gbc);


        viewDocButton.addActionListener(this);
        bookButton.addActionListener(this);
        viewConsltButton.addActionListener(this);
        closeButton.addActionListener(this);

        setUndecorated(true);
        setLocation(400,70);
        pack();
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == viewDocButton){
            this.dispose();
            new DoctorTable();


        } else if (e.getSource() == bookButton) {
            this.dispose();
            new BookConsultation();

        } else if (e.getSource() == viewConsltButton) {
            this.dispose();
            new PatientAccess();

        } else if (e.getSource() == closeButton) {
            Consultation.serialization();
            this.dispose();

        }
    }
}
