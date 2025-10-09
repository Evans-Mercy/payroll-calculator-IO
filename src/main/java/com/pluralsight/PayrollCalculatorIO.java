package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PayrollCalculatorIO {
    public static void main(String[] args) {
        String fileName = "src/main/resources/employees.csv"; //relative path

        try {
            FileReader fileReader = new FileReader(fileName);
            FileWriter writer = new FileWriter("C:/Users/Veteran/pluralsight/workbook-3/PayrollCalculatorIO/src/main/resources/payroll.csv"); //absolute path
            {
                //BufferedReader reads one line at a time from file
                BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName));

                String input;

                while ((input = bufferedReader.readLine()) != null) {

                    //Split breaks each line into parts
                    String[] sections = input.split("/|");

                    //Convert values to correct type
                    int id = Integer.parseInt(sections[0]);
                    String name = sections[1];
                    double hoursWorked = Double.parseDouble(sections[2]);
                    double payRate = Double.parseDouble(sections[3]);

                    //Employee object instantiation
                    Employee employee = new Employee(id, name, hoursWorked, payRate);

                    //Print employee info
                    System.out.printf("Employee ID: %d | Name: %-20s | Gross Pay: $%.2f%n",
                            employee.getEmployeeId(),
                            employee.getName(),
                            employee.getGrossPay());
                    writer.write(String.format("Employee ID: %d | Name: %-20s | Gross Pay: $%.2f%n",
                            employee.getEmployeeId(),
                            employee.getName(),
                            employee.getGrossPay()));

                    //Close files
                    bufferedReader.close();
                    writer.close();
                }
            }
        }
        catch (IOException e) {
            System.out.println("Error reading this file: " + e);
        }
    }
}
