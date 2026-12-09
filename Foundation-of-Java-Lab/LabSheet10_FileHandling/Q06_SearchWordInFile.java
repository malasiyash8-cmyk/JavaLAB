import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

// Q6. Search a word in notes.txt and count its occurrences
public class Q06_SearchWordInFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the word to search: ");
        String word = sc.nextLine().trim();
        sc.close();

        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("notes.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(word.toLowerCase())) {
                    // count every occurrence in this line
                    for (String w : line.split("\\W+")) {
                        if (w.equalsIgnoreCase(word)) count++;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error: could not read notes.txt (" + e.getMessage() + ")");
            return;
        }

        if (count > 0) {
            System.out.println("Word '" + word + "' FOUND. Occurrences: " + count);
        } else {
            System.out.println("Word '" + word + "' NOT found.");
        }
    }
}
