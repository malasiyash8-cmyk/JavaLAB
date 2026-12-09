import java.io.FileReader;
import java.io.IOException;

// Q8. Count vowels, consonants, digits and spaces in input.txt
public class Q08_CountVowelsConsonantsDigitsSpaces {
    public static void main(String[] args) {
        int vowels = 0, consonants = 0, digits = 0, spaces = 0;

        try (FileReader fr = new FileReader("input.txt")) {
            int ch;
            while ((ch = fr.read()) != -1) {
                char c = Character.toLowerCase((char) ch);

                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowels++;
                } else if (c >= 'a' && c <= 'z') {
                    consonants++;
                } else if (c >= '0' && c <= '9') {
                    digits++;
                } else if (c == ' ') {
                    spaces++;
                }
            }
            System.out.println("Vowels     : " + vowels);
            System.out.println("Consonants : " + consonants);
            System.out.println("Digits     : " + digits);
            System.out.println("Spaces     : " + spaces);
        } catch (IOException e) {
            System.out.println("Error: could not read input.txt (" + e.getMessage() + ")");
        }
    }
}
