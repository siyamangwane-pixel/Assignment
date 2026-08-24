/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicarehospitalpatientadmissionsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
/**
 *
 * @author mangwane
 */
public class Reports{

    // Patient Class Definition
    static class Patient {
        private final String patientId;
        private final String firstName;
        private final String lastName;
        private final int age;
        private final String gender;
        private final String medicalCondition;
        private final String patientCategory;

        public Patient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, String patientCategory) {
            this.patientId = patientId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.age = age;
            this.gender = gender;
            this.medicalCondition = medicalCondition;
            this.patientCategory = patientCategory;
        }

        public String getPatientId() { return patientId; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public int getAge() { return age; }
        public String getGender() { return gender; }
        public String getMedicalCondition() { return medicalCondition; }
        public String getPatientCategory() { return patientCategory; }

        public void displayPatientDetails() {
            System.out.println(String.format("| %-10s | %-20s | %-5d | %-8s | %-18s | %-12s |", 
                patientId, (firstName + " " + lastName), age, gender, medicalCondition, patientCategory));
        }

        void displayDetails() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

    private static final ArrayList<Patient> patientList = new ArrayList<>();
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int TOTAL_BEDS = ROWS * COLS; // 20 Beds
    private static final String[][] wardBeds = new String[ROWS][COLS];
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeWardLayout();

        int choice = 0;
        while (choice != 5) {
            System.out.println("\n=== MEDICARE HOSPITAL WARD REPORTS ===");
            System.out.println("1. Generate Complete Patient Report (Sorted)");
            System.out.println("2. Generate Ward Bed Occupancy Report");
            System.out.println("3. Display Available & Occupied Beds");
            System.out.println("4. Display Summary Ward Statistics");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                switch (choice) {
                    case 1 -> generatePatientReport();
                    case 2 -> generateBedOccupancyReport();
                    case 3 -> displayAvailableAndOccupiedBeds();
                    case 4 -> displaySummaryStatistics();
                    case 5 -> System.out.println("Exiting Report System...");
                    default -> System.out.println("Invalid option! Select a choice from 1 to 5.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    private static void initializeWardLayout() {
        int bedNumber = 1;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                wardBeds[r][c] = String.format("B%02d", bedNumber++);
            }
        }
    }

    // 1. Patient Report with Sorting & Formatting
    private static void generatePatientReport() {
        if (patientList.isEmpty()) {
            System.out.println("\nNo patient records available to generate a report.");
            return;
        }

        // Sorting Patient Records Alphabetically by First Name
        Collections.sort(patientList, (Patient p1, Patient p2) -> p1.getFirstName().compareToIgnoreCase(p2.getFirstName()));

        System.out.println("\n=========================================================================================");
        System.out.println("                                REGISTERED PATIENTS REPORT                                ");
        System.out.println("=========================================================================================");
        System.out.println(String.format("| %-10s | %-20s | %-5s | %-8s | %-18s | %-12s |", 
            "ID", "FULL NAME", "AGE", "GENDER", "CONDITION", "CATEGORY"));
        System.out.println("-----------------------------------------------------------------------------------------");

        for (Patient patient : patientList) {
            patient.displayPatientDetails();
        }
        System.out.println("=========================================================================================");
    }

    // 2. Bed Occupancy Report & Occupancy Percentage
    private static void generateBedOccupancyReport() {
        int occupiedCount = getOccupiedBedCount();
        int availableCount = TOTAL_BEDS - occupiedCount;
        double occupancyPercentage = ((double) occupiedCount / TOTAL_BEDS) * 100;

        System.out.println("\n==============================================");
        System.out.println("           WARD BED OCCUPANCY REPORT          ");
        System.out.println("==============================================");
        System.out.println("Total Ward Capacity    : " + TOTAL_BEDS + " Beds");
        System.out.println("Total Occupied Beds    : " + occupiedCount);
        System.out.println("Total Available Beds   : " + availableCount);
        System.out.println(String.format("Ward Occupancy Rate    : %.2f%%", occupancyPercentage));
        System.out.println("==============================================");
    }

    // 3. Display Available & Occupied Beds Lists
    private static void displayAvailableAndOccupiedBeds() {
        System.out.println("\n--- AVAILABLE BEDS ---");
        boolean hasAvailable = false;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (!wardBeds[r][c].startsWith("[")) {
                    System.out.print(wardBeds[r][c] + "  ");
                    hasAvailable = true;
                }
            }
        }
        if (!hasAvailable) System.out.print("None (Ward is Full)");
        System.out.println();

        System.out.println("\n--- OCCUPIED BEDS ---");
        boolean hasOccupied = false;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (wardBeds[r][c].startsWith("[")) {
                    System.out.println("Bed Position [" + r + "][" + c + "] assigned to Patient " + wardBeds[r][c]);
                    hasOccupied = true;
                }
            }
        }
        if (!hasOccupied) System.out.println("None (All beds available)");
    }

    // 4. Display Summary Ward Statistics
    private static void displaySummaryStatistics() {
        int occupiedCount = getOccupiedBedCount();
        double occupancyPercentage = ((double) occupiedCount / TOTAL_BEDS) * 100;

        System.out.println("\n=== SUMMARY WARD STATISTICS ===");
        System.out.println("Total Registered Patients : " + patientList.size());
        System.out.println("Total Occupied Beds       : " + occupiedCount);
        System.out.println("Ward Occupancy Percentage : " + String.format("%.2f%%", occupancyPercentage));
    }

    // Helper: Count Occupied Beds in 2D Array
    private static int getOccupiedBedCount() {
        int count = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (wardBeds[r][c].startsWith("[")) {
                    count++;
                }
            }
        }
        return count;
    }
}