package FileHandling;
import java.io.*;

public class FileHandling {
    public static void main(String[] args) throws IOException {

        File f = new File("harshal.txt");
        f.createNewFile();

        System.out.println("File exists: " + f.exists());
        System.out.println("File name: " + f.getName());
        System.out.println("File path: " + f.getPath());
        System.out.println("Absolute path: " + f.getAbsolutePath());
        
        FileWriter fw=new FileWriter("harshal.txt");
        fw.write("hii my name is harshal");
        
        fw.append(" not sure about hcl tech");
        fw.close();
    }
}
