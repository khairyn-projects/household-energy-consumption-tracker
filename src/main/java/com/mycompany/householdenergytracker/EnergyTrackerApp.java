/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.householdenergytracker;

/**
 *
 * @author Lenovo x1 carbon
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class EnergyTrackerApp {
    
   // Fixed values used when calculating costs and identifying high usage
    private static final double ELECTRICITY_RATE = 0.50;
    private static final double HIGH_USAGE_LIMIT = 100.0;
    
    public static void main(String[] args) {

       
        Scanner input = new Scanner(System.in);

        Household household = new Household("My Household");

        int choice = 0;

        System.out.println("======================================");
        System.out.println("  Household Energy Consumption Tracker");
        System.out.println("======================================");

        // repeatedly display menu until user selects Exit
        do {
            displayMenu();

            try {
                System.out.print("Enter your choice: ");
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1:
                        addAppliance(input, household);
                        break;

                    case 2:
                        recordUsage(input, household);
                        break;

                    case 3:
                        viewAllAppliances(household);
                        break;

                    case 4:
                        viewTotalConsumption(household, ELECTRICITY_RATE);
                        break;

                    case 5:
                        viewHighConsumptionAppliances(household, HIGH_USAGE_LIMIT);
                        break;

                    case 6:
                        System.out.println("Thank you for using the Household Energy Consumption Tracker.");
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter a number from 1 to 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter the correct data type.");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 6);

        input.close();
    }

    //display all available menu options to user 
    public static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add Appliance");
        System.out.println("2. Record / Update Usage");
        System.out.println("3. View All Appliances");
        System.out.println("4. View Total Consumption");
        System.out.println("5. View High-Consumption Appliances");
        System.out.println("6. Exit");
        System.out.println("===============================");
    }

    // collect appliance details from user and creates appropriate object which is then stored in household
    
    public static void addAppliance(Scanner input, Household household) {

        System.out.println("\nChoose Appliance Type");
        System.out.println("1. Light Appliance");
        System.out.println("2. Cooling Appliance");
        System.out.println("3. Kitchen Appliance");
        System.out.print("Enter appliance type: ");

        int type = input.nextInt();
        input.nextLine();
        
    // Validating appliance type 
    if (type < 1 || type > 3) {
        System.out.println("Invalid appliance type.");
        return;
    }

        System.out.print("Enter appliance name: ");
        String name = input.nextLine();

        System.out.print("Enter power rating in watts: ");
        double powerRating = input.nextDouble();

        System.out.print("Enter hours used: ");
        double hoursUsed = input.nextDouble();
        input.nextLine();

        // parent-class reference enables polymorphic storage of all subclasses 
        Appliance appliance;

        if (type == 1) {
            appliance = new LightAppliance(name, powerRating, hoursUsed);

        } else if (type == 2) {
            System.out.print("Enter efficiency factor: ");
            double efficiencyFactor = input.nextDouble();
            input.nextLine();

            appliance = new CoolingAppliance(name, powerRating, hoursUsed, efficiencyFactor);

        } else {

            System.out.print("Is the kitchen appliance in standby mode? (true/false): ");

            boolean isStandbyMode = input.nextBoolean();
            input.nextLine();

            appliance = new KitchenAppliance(
                name,
                powerRating,
                hoursUsed,
                isStandbyMode
        );
    }

    household.addAppliance(appliance);

    System.out.println("Appliance added successfully.");
}

    // allows user to select appliance and update hours used 
    public static void recordUsage(Scanner input, Household household) {

        if (household.hasNoAppliances()) {
            System.out.println("\nNo appliances available. Please add an appliance first.");
            return;
        }

        System.out.println("\nSelect appliance to update usage:");

        for (int i = 0; i < household.getAppliances().size(); i++) {
            System.out.println((i + 1) + ". " + household.getAppliances().get(i).getName());
        }

        System.out.print("Enter appliance number: ");
        int applianceNumber = input.nextInt();

        if (applianceNumber < 1 || applianceNumber > household.getAppliances().size()) {
            System.out.println("Invalid appliance number.");
            input.nextLine();
            return;
        }

        Appliance selectedAppliance = household.getAppliances().get(applianceNumber - 1);

        System.out.print("Enter new hours used: ");
        double newHours = input.nextDouble();
        input.nextLine();

        selectedAppliance.setHoursUsed(newHours);

        System.out.println("Usage updated successfully.");
    }

    // displays info and calculated energy consumption of  every appliance in the household
    public static void viewAllAppliances(Household household) {

        System.out.println("\n========== ALL APPLIANCES ==========");
        household.displayAllAppliances();
    }

    // calculates and displays total energy consumption, average appliance consumption and estimated electricity cost
    public static void viewTotalConsumption(Household household, double electricityRate) {

        if (household.hasNoAppliances()) {
            System.out.println("\nNo appliances available. Please add an appliance first.");
            return;
        }

        double totalConsumption = household.calculateTotalConsumption();
        double averageConsumption = household.calculateAverageConsumption();
        double totalCost = household.calculateTotalCost(electricityRate);

        System.out.println("\n========== ENERGY SUMMARY ==========");
        System.out.printf("Total Energy Consumption: %.2f kWh\n", totalConsumption);
        System.out.printf("Average Energy Consumption: %.2f kWh\n", averageConsumption);
        System.out.printf("Estimated Electricity Cost: RM %.2f\n", totalCost);
    }

    // displays appliances which calculated energy consumption is equal or greater than high usage limit
    public static void viewHighConsumptionAppliances(Household household, double highUsageLimit) {

        if (household.hasNoAppliances()) {
            System.out.println("\nNo appliances available. Please add an appliance first.");
            return;
        }

        System.out.println("\n========== HIGH-CONSUMPTION APPLIANCES ==========");
        System.out.println("Appliances using " + highUsageLimit + " kWh or more:");

        household.displayHighConsumptionAppliances(highUsageLimit);
    }
}
