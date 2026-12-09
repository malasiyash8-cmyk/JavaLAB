import java.io.File;
import java.util.Scanner;

// Q7. Display file information using the File class
public class Q07_DisplayFileInformation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name: ");
        String name = sc.nextLine();
        sc.close();

        File f = new File(name);

        System.out.println("Exists        : " + f.exists());
        if (f.exists()) {
            System.out.println("File name     : " + f.getName());
            System.out.println("Absolute path : " + f.getAbsolutePath());
            System.out.println("File size     : " + f.length() + " bytes");
            System.out.println("Is a file     : " + f.isFile());
            System.out.println("Is directory  : " + f.isDirectory());
            System.out.println("Readable      : " + f.canRead());
            System.out.println("Writable      : " + f.canWrite());
        } else {
            System.out.println("The file does not exist.");
        }
    }
}
