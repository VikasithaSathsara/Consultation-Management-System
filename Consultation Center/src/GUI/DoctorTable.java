package GUI;

import Classes.Doctor;
import Classes.DoctorComparator;
import Classes.WestminsterSkinConsultationManager;
import GUI.table.DoctorTableModel;

import javax.swing.*;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class DoctorTable extends JFrame implements ActionListener {

    JPanel panel = new JPanel();
    JButton back;
    JTable table;

    public DoctorTable() {
        WestminsterSkinConsultationManager.readFile();
        initializer();

        add(panel);
        panel.setBackground(Color.darkGray);

        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);

        back = new JButton("Back");
        back.setBackground(Color.WHITE);

        JLabel doctorsAvailableLbl = new JLabel("Doctors Available",SwingConstants.CENTER);
        doctorsAvailableLbl.setForeground(Color.WHITE);
        doctorsAvailableLbl.setFont(new Font("Arial",Font.BOLD | Font.ITALIC,18));

        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(20,20,0,20);
        gbc.gridwidth = 4;
        gbc.gridy = 0;
        panel.add(doctorsAvailableLbl,gbc);

        gbc.gridwidth = 3;
        gbc.gridy = 1;
        panel.add(table.getTableHeader(),gbc);

        gbc.insets = new Insets(0,20,0,20);
        gbc.gridy = 2;
        panel.add(table,gbc);

        gbc.insets = new Insets(20,20,10,20);
        gbc.gridwidth = 1;
        gbc.gridx = 2;
        gbc.gridy = 3;
        panel.add(back,gbc);

        setUndecorated(true);
        setLocation(400,100);
        pack();
        setVisible(true);
        back.addActionListener(this);
    }

    public  void initializer() {
        ArrayList<Doctor> myList = new ArrayList<>();


        Doctor[] doctors = WestminsterSkinConsultationManager.doctorList;
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i]!=null) myList.add(doctors[i]);
        }
        myList.sort(new DoctorComparator());

        DoctorTableModel tableModel = new DoctorTableModel(myList);
        table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setPreferredSize(new Dimension(200,300));


        TableColumnModel columnModel = table.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(100);
        columnModel.getColumn(1).setPreferredWidth(100);
        columnModel.getColumn(2).setPreferredWidth(150);
        columnModel.getColumn(3).setPreferredWidth(150);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.dispose();
        new Home();

    }
}
