import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

// Q2. Read student.txt (created in Q1) and display it
public class Q02_ReadDataFromFile {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("student.txt"))) {
            String line;
            System.out.println("----- Contents of student.txt -----");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: student.txt does not exist. Run Q01 first.");
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
}
