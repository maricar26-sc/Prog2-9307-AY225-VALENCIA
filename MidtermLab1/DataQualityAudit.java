package MidtermLab1;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class DataQualityAudit {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            File file = null;

            // LOOP until valid file
            while (true) {
                try {
                    System.out.print("Enter dataset file path: ");
                    String path = scanner.nextLine();

                    file = new File(path);

                    if (!file.exists()) {
                        System.out.println("ERROR: File does not exist.\n");
                        continue;
                    }

                    if (!file.canRead()) {
                        System.out.println("ERROR: File is not readable.\n");
                        continue;
                    }

                    if (!path.toLowerCase().endsWith(".csv")) {
                        System.out.println("ERROR: File is not in CSV format.\n");
                        continue;
                    }

                    break;

                } catch (Exception e) {
                    System.out.println("Unexpected error: " + e.getMessage());
                }
            }

            analyzeData(file);
        }
    }

    public static void analyzeData(File file) {

        int totalRecords = 0;
        int missingValues = 0;
        int negativeSales = 0;
        int invalidDates = 0;
        int duplicateRecords = 0;

        Set<String> transactionIDs = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                totalRecords++;

                String[] parts = line.split(",");

                if (parts.length < 5) {
                    missingValues++;
                    continue;
                }

                DataRecord record = new DataRecord(
                        parts[0].trim(),
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim()
                );

                // Check Missing Values
                if (record.hasMissingValues()) {
                    missingValues++;
                }

                // Check Negative Sales
                try {
                    double sales = Double.parseDouble(record.getSales());
                    if (sales < 0) {
                        negativeSales++;
                    }
                } catch (NumberFormatException e) {
                    missingValues++;
                }

                // Check Invalid Date
                try {
                    LocalDate.parse(record.getDate());
                } catch (DateTimeParseException e) {
                    invalidDates++;
                }

                // Check Duplicate TransactionID
                if (transactionIDs.contains(record.getTransactionID())) {
                    duplicateRecords++;
                } else {
                    transactionIDs.add(record.getTransactionID());
                }
            }

            printReport(totalRecords, missingValues, negativeSales, invalidDates, duplicateRecords);

        } catch (IOException e) {
            System.out.println("File processing error: " + e.getMessage());
        }
    }

    public static void printReport(int total, int missing, int negative, int invalid, int duplicate) {

        System.out.println("\n================ DATA QUALITY REPORT ================");
        System.out.println("Total Records       : " + total);
        System.out.println("Missing Values      : " + missing);
        System.out.println("Negative Sales      : " + negative);
        System.out.println("Invalid Dates       : " + invalid);
        System.out.println("Duplicate Records   : " + duplicate);
        System.out.println("=====================================================");
    }
}