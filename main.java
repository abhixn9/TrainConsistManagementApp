import java.util.ArrayList;
import java.util.List;

public class TrainConsistAppUC1 {

    public static void main(String[] args) {

        // Welcome message
        System.out.println("=======================================");
        System.out.println("  === Train Consist Management App === ");
        System.out.println("=======================================\n");

        // Initialize empty train consist
        List<String> trainConsist = new ArrayList<>();

        // Display initial bogie count
        System.out.println("Train consist initialized.");
        System.out.println("Initial number of bogies: " + trainConsist.size());

        // Program continues...
        System.out.println("\nSystem ready to add bogies...");
    }
}