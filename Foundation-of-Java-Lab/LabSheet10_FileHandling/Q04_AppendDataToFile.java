import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Q4. Append a student record to students.txt without deleting old content
public class Q04_AppendDataToFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll Number : ");
        String roll = sc.nextLine();
        System.out.print("Enter Marks       : ");
        String marks = sc.nextLine();

        // 'true' = append mode
        try (FileWriter fw = new FileWriter("students.txt", true)) {
            fw.write("Name: " + name + ", Roll No: " + roll + ", Marks: " + marks + "\n");
            System.out.println("Record appended successfully.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
