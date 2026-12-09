import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Q10. File-based employee management: store in employees.txt and search by ID
public class Q10_FileBasedEmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ---- Part 1: accept and store employee ----
        System.out.print("Enter Employee ID   : ");
        String id = sc.nextLine().trim();
        System.out.print("Enter Employee Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Department    : ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary        : ");
        String salary = sc.nextLine();

        try (FileWriter fw = new FileWriter("employees.txt", true)) {   // append so older employees stay
            fw.write(id + "," + name + "," + dept + "," + salary + "\n");
            System.out.println("Employee record saved.\n");
        } catch (IOException e) {
            System.out.println("Error while writing: " + e.getMessage());
        }

        // ---- Part 2: search by ID ----
        System.out.print("Enter Employee ID to search: ");
        String searchId = sc.nextLine().trim();
        sc.close();

        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4 && p[0].trim().equals(searchId)) {
                    System.out.println("\n--- Employee Record ---");
                    System.out.println("ID         : " + p[0]);
                    System.out.println("Name       : " + p[1]);
                    System.out.println("Department : " + p[2]);
                    System.out.println("Salary     : " + p[3]);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Employee record not found.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: employees.txt does not exist.");
        } catch (IOException e) {
            System.out.println("Error while reading: " + e.getMessage());
        }
    }
}
