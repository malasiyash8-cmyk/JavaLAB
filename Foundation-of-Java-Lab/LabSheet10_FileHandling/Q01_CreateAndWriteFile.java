import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// Q1. Create student.txt and write Name, Roll Number, Course, Semester
public class Q01_CreateAndWriteFile {
    public static void main(String[] args) {
        File file = new File("student.txt");

        try {
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists, it will be overwritten.");
            }

            FileWriter writer = new FileWriter(file);
            writer.write("Student Name : Vineet Giri\n");
            writer.write("Roll Number  : 101\n");
            writer.write("Course       : BCA\n");
            writer.write("Semester     : 2\n");
            writer.close();

            System.out.println("Data written to student.txt successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
