package file_handling;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Hellos {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

       
        File folder = new File("C:\\CyberSuccess");
        folder.mkdir();                                                 //folder created

        File f = new File(folder, "info.txt");
        f.createNewFile();                                               //file created

       
        System.out.println("Enter any type of data:");                   //input data
        String str = sc.nextLine();

       
        FileWriter w = new FileWriter(f);                                //write data
        w.write(str);
        w.close();

        // Variables
        int upper = 0, lower = 0;
        int digit = 0, special = 0, total = 0;

        // Read file
        FileReader r = new FileReader(f);

        int ch;

        while ((ch = r.read()) != -1) {

            total++;

            if (ch >= 'A' && ch <= 'Z') {
                upper++;
            }
            else if (ch >= 'a' && ch <= 'z') {
                lower++;
            }
            else if (ch >= '0' && ch <= '9') {
                digit++;
            }
            else if (ch != ' ') {
                special++;
            }
        }

        r.close();

        // Create report file
        File report = new File(folder, "report.txt");

        FileWriter rw = new FileWriter(report);

        rw.write("Uppercase: " + upper + "\n");
        rw.write("Lowercase: " + lower + "\n");
        rw.write("Digits: " + digit + "\n");
        rw.write("Special Characters: " + special + "\n");
        rw.write("Total Characters: " + total);

        rw.close();

        System.out.println("Report created ");

        sc.close();
    }
}