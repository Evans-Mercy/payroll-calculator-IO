package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PayrollCalculatorIO {
    public static void main(String[] args) {
        String fileName = "C:\\Users\\Veteran\\pluralsight\\workbook-3\\PayrollCalculatorIO\\src\\main\\resources\\employees.csv";

        try{
            //BufferedReader reads one line at a time from file
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            String line;

            while((line = reader.readLine()) != null){

                //Split breaks each line into parts
                String[] tokens = line.split("\\|");

                //Convert values to correct type
                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                double hoursWorked = Double.parseDouble(tokens[2]);
                double payRate = Double.parseDouble(tokens[3]);

                //Employee object instantiation
                Employee employee = new Employee(id, name, hoursWorked, payRate);

                //Print employee info
                System.out.printf("Employee ID: %d | Name: %-20s | Gross Pay: $%.2f%n",
                        employee.getEmployeeId(),
                        employee.getName(),
                        employee.getGrossPay());
            }

            //Close file
            reader.close();
        }
        catch (IOException e) {
            System.out.println("Error reading this file: " + e);
        }
    }
}
