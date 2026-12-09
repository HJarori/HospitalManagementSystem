package FileHandling.AssignmentFileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class q3 {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\jaror\\OneDrive\\Desktop\\HCL JAVA\\FileHandling\\AssignmentFileHandling\\q3.java";
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("Welcome to File Handling");
            System.out.println("Initial text written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
            return;
        }
        try (FileWriter appender = new FileWriter(filePath, true)) {
            appender.append(" Stored in another folder");
            System.out.println("Text appended successfully.");
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }
}