package Classes;

import org.junit.jupiter.api.BeforeAll;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WestminsterSkinConsultationManagerTest {

    static WestminsterSkinConsultationManager manager = new WestminsterSkinConsultationManager();
    static Scanner scanner;

    static {
        try {
            scanner = new Scanner(new FileReader("test/Classes/Testing.txt"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @BeforeAll
    public static void setUp() {

    }

    @org.junit.jupiter.api.Test
    void addDoctor() {
        scanner.nextLine();
        manager.addDoctor(scanner);
        assertEquals(2,WestminsterSkinConsultationManager.getAvailableDoctors());
    }

    @org.junit.jupiter.api.Test
    void deleteDoctor() {
        scanner.nextLine();
        manager.addDoctor(scanner);
        assertEquals(1,WestminsterSkinConsultationManager.getAvailableDoctors());
        scanner.nextLine();
        manager.deleteDoctor(scanner);
        assertEquals(0,WestminsterSkinConsultationManager.getAvailableDoctors());

        scanner.nextLine();
        manager.addDoctor(scanner);
        assertEquals(1,WestminsterSkinConsultationManager.getAvailableDoctors());
        String i=scanner.nextLine();
        System.out.println(i);
        manager.deleteDoctor(scanner);
        assertEquals(1,WestminsterSkinConsultationManager.getAvailableDoctors());

    }

    @org.junit.jupiter.api.Test
    void printListOfDoctors() {
        manager.printListOfDoctors();

    }

    @org.junit.jupiter.api.Test
    void saveInFile() throws IOException {
        manager.saveInFile();
    }
}