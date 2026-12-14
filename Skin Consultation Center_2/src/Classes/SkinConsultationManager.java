package Classes;

import java.io.IOException;
import java.util.Scanner;

public interface SkinConsultationManager {

    void addDoctor(Scanner input1) throws IOException;
    void deleteDoctor(Scanner input1);
    boolean printListOfDoctors();
   // void findDoctor();
    boolean saveInFile() throws IOException;
}
