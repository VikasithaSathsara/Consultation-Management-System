import Classes.Consultation;
import Classes.WestminsterSkinConsultationManager;
import GUI.Home;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        WestminsterSkinConsultationManager.readFile();
        option();
    }

    public static void option() throws IOException {

        boolean isLooping = true;

        while (isLooping) {
            Scanner input1 = new Scanner(System.in);
            System.out.println();
            System.out.println("-----Select your User mode ------");
            System.out.println(" 1. Manager ");
            System.out.println(" 2. Other user ");
            System.out.println();
            System.out.print("Select Option : ");

            try{

                int option = Integer.parseInt(input1.nextLine());

                if (option == 1) {
                    WestminsterSkinConsultationManager manager = new WestminsterSkinConsultationManager();
                    System.out.println();
                    System.out.println("=============================");
                    System.out.println("    Manager Confirmation     ");
                    System.out.println("=============================");
                    System.out.print("Enter the Manager ID : ");

                    String managerID = input1.nextLine();
                    if (managerID.equals("w1871320") || managerID.equals("w1871321") || managerID.equals("w1871322")) {
                        manager.menu();
                    } else {
                        System.out.println("Invalid ID...");
                    }

                } else if (option == 2) {
                    new Home();
                    isLooping = false;

                } else {
                    System.out.println("Invalid Input...");
                }
            }catch (NumberFormatException e){
                System.out.println("Please Enter an Integer...");

            }

        }
    }
}
