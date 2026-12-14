package Classes;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;

import static java.lang.String.format;

public class Person implements Serializable,Comparable<Person> {

    private static final long serialVersionUID = 4L;

    private String firstName;
    private String surName;
    private String address;
    private Date DOB;
    private String mobileNumber;

    public  Person(){

    }

    public Person(String firstName,String surName,String address,Date DOB,String mobileNumber){
        this.firstName = firstName;
        this.surName = surName;
        this.address = address;
        this.DOB = DOB;
        this.mobileNumber = mobileNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public String getSurName() {

        return surName;
    }

    public void setSurName(String surName) {

        this.surName = surName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getDOB() {

        return DOB;
    }

    public void setDOB(String DOB) throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        this.DOB = formatter.parse(DOB);
    }

    public String getMobileNumber() {

        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {

        this.mobileNumber = mobileNumber;
    }

////////////////////////////////////////////////////////////////////
    public static boolean checkName(String firstName,String surName){

        if(firstName.equals("")||surName.equals("")){
            return false;
        }else return true;
    }

    public static Date checkDOB(String DOB) {

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        try {
            return formatter.parse(DOB);

        } catch (ParseException e) {
            return null;
        }
    }

    public static boolean checkMobileNumber(String mobileNumber){

        if(mobileNumber.equals("")){
            return false;
        }else return (mobileNumber.length() == 10);
    }

    public static boolean checkAddress(String address){

        if(address.equals("")){
            return false;
        }else return true;
    }



    public static String checkNotes(String notes){

        if(notes.equals("")){
            return null;
        }else return notes;
    }


    @Override
    public String toString() {
        return
                "SurName = " + surName + "\n" +
                "First Name = " + firstName + "\n" +
                "Address = " + address + "\n" +
                "DOB = " + DOB + "\n" +
                "Mobile Number = " + mobileNumber + "\n";
    }

    @Override
    public int compareTo(Person o) {
        return o.getSurName().compareTo(this.surName);
    }
}
