import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// Q3. Count lines, words and characters in data.txt
public class Q03_CountCharsWordsLines {
    public static void main(String[] args) {
        int lines = 0, words = 0, chars = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                chars += line.length();
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }
            System.out.println("Number of lines      : " + lines);
            System.out.println("Number of words      : " + words);
            System.out.println("Number of characters : " + chars);
        } catch (IOException e) {
            System.out.println("Error: could not read data.txt (" + e.getMessage() + ")");
        }
    }
}
