package FileHandling.AssignmentFileHandling;
import java.io.*;

public class q1 {
    public static void main(String[] args) throws IOException{
        File f = new File("C:\\Users\\jaror\\OneDrive\\Desktop\\HCL JAVA\\FileHandling\\AssignmentFileHandling\\q1.java");
            if (f.exists()) {
                System.out.println("File already exists");
            } else {
                boolean created = f.createNewFile();
                if (created) {
                    System.out.println("File created successfully: ");
                } else {
                    System.out.println("Failed to create the file.");
                }
            }
    }
}