import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Q9. Store 5 student records in student_records.txt, then read and display them
public class Q09_StudentRecordFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (FileWriter fw = new FileWriter("student_records.txt")) {
            for (int i = 1; i <= 5; i++) {
                System.out.println("\nEnter details of student " + i + ":");
                System.out.print("Roll Number: ");
                String roll = sc.nextLine();
                System.out.print("Name       : ");
                String name = sc.nextLine();
                System.out.print("Course     : ");
                String course = sc.nextLine();
                System.out.print("Marks      : ");
                String marks = sc.nextLine();

                fw.write(roll + "," + name + "," + course + "," + marks + "\n");
            }
            System.out.println("\nRecords saved to student_records.txt");
        } catch (IOException e) {
            System.out.println("Error while writing: " + e.getMessage());
            return;
        } finally {
            sc.close();
        }

        System.out.println("\n----- Student Records -----");
        System.out.printf("%-8s %-15s %-10s %-6s%n", "Roll", "Name", "Course", "Marks");
        try (BufferedReader br = new BufferedReader(new FileReader("student_records.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                System.out.printf("%-8s %-15s %-10s %-6s%n", p[0], p[1], p[2], p[3]);
            }
        } catch (IOException e) {
            System.out.println("Error while reading: " + e.getMessage());
        }
    }
}
