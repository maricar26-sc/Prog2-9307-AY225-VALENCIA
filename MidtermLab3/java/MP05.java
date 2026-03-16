package MidtermLab3.java;

import java.io.*;
import java.util.*;

public class MP05 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter CSV dataset file path: ");
        String filePath = scanner.nextLine();

        System.out.print("Enter column number (starting at 0): ");
        int columnIndex = scanner.nextInt();

        try{

            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;

            while((line = br.readLine()) != null){

                // Split CSV row by comma
                String[] columns = line.split(",");

                // Check if column exists
                if(columnIndex < columns.length){
                    System.out.println(columns[columnIndex]);
                }

            }

            br.close();

        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}