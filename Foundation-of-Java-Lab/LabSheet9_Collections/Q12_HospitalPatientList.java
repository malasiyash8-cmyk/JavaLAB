import java.util.ArrayList;
import java.util.HashSet;

// Q12. Hospital patient list: names in ArrayList, unique IDs in HashSet
public class Q12_HospitalPatientList {
    public static void main(String[] args) {
        ArrayList<String> patientNames = new ArrayList<>();
        HashSet<String> patientIds = new HashSet<>();

        // Add
        patientNames.add("Ravi Kumar");
        patientNames.add("Sunita Devi");
        patientNames.add("Ajay Singh");
        patientIds.add("P101");
        patientIds.add("P102");
        patientIds.add("P103");
        patientIds.add("P102");   // duplicate ID ignored

        System.out.println("Patient Names: " + patientNames);
        System.out.println("Patient IDs  : " + patientIds);

        // Search
        System.out.println("\nIs 'Ajay Singh' a patient? " + patientNames.contains("Ajay Singh"));
        System.out.println("Is ID 'P105' registered?   " + patientIds.contains("P105"));

        // Remove
        patientNames.remove("Sunita Devi");
        patientIds.remove("P102");

        System.out.println("\nAfter removal:");
        System.out.println("Patient Names: " + patientNames);
        System.out.println("Patient IDs  : " + patientIds);
    }
}
