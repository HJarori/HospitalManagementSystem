package FileHandling.AssignmentFileHandling;

import java.io.File;

public class q2 {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\jaror\\OneDrive\\Desktop\\HCL JAVA\\FileHandling\\AssignmentFileHandling\\q2.java");

        System.out.println("File Name: " + file.getName());
        System.out.println("Path: " + file.getPath());
        System.out.println("Absolute Path: " + file.getAbsolutePath());
    }
}
