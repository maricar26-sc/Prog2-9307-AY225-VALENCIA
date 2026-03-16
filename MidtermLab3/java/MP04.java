package MidtermLab3.java;

import java.io.*;
import java.util.*;

public class MP04 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter CSV dataset file path: ");
        String filePath = scanner.nextLine();

        int validRows = 0;

        try{

            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;

            while((line = br.readLine()) != null){

                // Ignore empty rows
                if(!line.trim().isEmpty()){
                    validRows++;
                }

            }

            br.close();

            System.out.println("Total valid rows: " + validRows);

        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}