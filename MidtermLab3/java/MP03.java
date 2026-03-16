package MidtermLab3.java;

import java.io.*;
import java.util.*;

/*
 MP03 - Search for a keyword in the dataset
 This program reads a CSV file and searches for a keyword entered by the user.
*/

public class MP03 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask user to enter dataset path
        System.out.print("Enter CSV dataset file path: ");
        String filePath = scanner.nextLine();

        // Ask user for keyword to search
        System.out.print("Enter keyword to search: ");
        String keyword = scanner.nextLine();

        int matchCount = 0;

        try {
            // BufferedReader reads text efficiently
            BufferedReader br = new BufferedReader(new FileReader(filePath));

            String line;

            // Read file line by line
            while ((line = br.readLine()) != null) {

                // Check if row contains the keyword
                if (line.toLowerCase().contains(keyword.toLowerCase())) {
                    System.out.println(line); // display matching row
                    matchCount++;
                }
            }

            br.close();

            System.out.println("\nTotal matching rows: " + matchCount);

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        scanner.close();
    }
}