package com.pluralsight;

import java.io.*;

public class PayrollCalculatorIO {
    public static void main(String[] args) {
        String fileName = "src/main/resources/employees.csv"; //relative path

        try {
            FileWriter writer = new FileWriter("src/main/resources/payroll.csv"); //absolute path

            //BufferedReader reads one line at a time from file
            FileReader reader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);

                //Split breaks each line into parts
                String[] sections = line.split("\\|");
                System.out.println(sections[0]);
/*
                //Convert values to correct type
                int id = Integer.parseInt(sections[0]);
                String name = sections[1];
                double hoursWorked = Double.parseDouble(sections[2]);
                double payRate = Double.parseDouble(sections[3]);

                //Employee object instantiation
                Employee employee = new Employee(id, name, hoursWorked, payRate);

                //Print employee info
                System.out.printf("Employee ID: %d | Name: %s | Gross Pay: $%.2f%n",
                        employee.getEmployeeId(),
                        employee.getName(),
                        employee.getGrossPay());
                writer.write(String.format("Employee ID: %d | Name: %s | Gross Pay: $%.2f%n",
                        employee.getEmployeeId(),
                        employee.getName(),
                        employee.getGrossPay()));
*/
                //Close files
//                bufferedReader.close();
//                writer.close();
            }

        }
        catch (FileNotFoundException e) {
            System.out.println("Couldn't find the file: " + e);
        }
        catch (IOException e) {
            System.out.println("Error reading this file: " + e);
        }
    }
}
