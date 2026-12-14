package GUI.table;

import Classes.Doctor;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class DoctorTableModel extends AbstractTableModel {

    private final String[] columnNames = {"Sur name","First Name","Specialization","Medical Licence Number"};
    private ArrayList<Doctor> myList;

    public DoctorTableModel(ArrayList<Doctor> bkList) {
        myList = bkList;
    }
    public int getColumnCount() {
        return columnNames.length;
    }
    public int getRowCount() {
    return myList.size();
    }

    public Object getValueAt(int row, int col) {
        Object temp = null;
        if(col == 0){
            temp = myList.get(row).getSurName();

        } else if (col == 1) {
             temp = myList.get(row).getFirstName();

        }else if (col == 2) {
            temp = myList.get(row).getSpecialization();

        }else if (col == 3) {
            temp = (myList.get(row).getMedicalLicenceNumber());
        }return temp;
    }

     public String getColumnName(int col) {
        return columnNames[col];

    }

    public Class<?> getColumnClass(int col) {
        return String.class;

    }


}
