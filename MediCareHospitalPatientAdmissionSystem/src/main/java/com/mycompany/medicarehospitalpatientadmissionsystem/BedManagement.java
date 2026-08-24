/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicarehospitalpatientadmissionsystem;

import java.util.Scanner;

/**
 *
 * @author mangwane
 */
public class BedManagement {

    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final String[][] wardBeds = new String[ROWS][COLS];
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeWardLayout();

        int choice = 0;
        while (choice != 6) {
            System.out.println("\n=== MEDICARE HOSPITAL BED MANAGEMENT ===");
            System.out.println("1. Display Complete Ward Layout");
            System.out.println("2. Display Available Beds");
            System.out.println("3. Display Occupied Beds");
            System.out.println("4. Allocate Bed to Inpatient");
            System.out.println("5. Release Bed (Discharge Patient)");
            System.out.println("6. Exit");
            System.out.print("Enter choice (1-6): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); 

                switch (choice) {
                    case 1 -> displayWardLayout();
                    case 2 -> displayAvailableBeds();
                    case 3 -> displayOccupiedBeds();
                    case 4 -> allocateBed();
                    case 5 -> releaseBed();
                    case 6 -> System.out.println("Exiting Bed Management System...");
                    default -> System.out.println("Invalid option! Select a choice from 1 to 6.");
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

    private static void displayWardLayout() {
        System.out.println("\n--- COMPLETE WARD LAYOUT (4x5) ---");
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.print(wardBeds[r][c] + "\t");
            }
            System.out.println();
        }
    }

    private static void displayAvailableBeds() {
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
        System.out.println();
        if (!hasAvailable) {
            System.out.println("No available beds found in the ward.");
        }
    }

    private static void displayOccupiedBeds() {
        System.out.println("\n--- OCCUPIED BEDS ---");
        boolean hasOccupied = false;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (wardBeds[r][c].startsWith("[")) {
                    System.out.println("Bed Position [" + r + "][" + c + "] : " + wardBeds[r][c]);
                    hasOccupied = true;
                }
            }
        }
        if (!hasOccupied) {
            System.out.println("No beds are currently occupied.");
        }
    }

    private static void allocateBed() {
 
        if (isWardFull()) {
            System.out.println("Error: Cannot allocate bed. The ward is completely full!");
            return;
        }

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine().trim();

        System.out.print("Is this patient registered as an 'Inpatient'? (yes/no): ");
        String categoryInput = scanner.nextLine().trim();

        if (!categoryInput.equalsIgnoreCase("yes")) {
            System.out.println("Allocation Failed: Only registered Inpatients are permitted to be allocated a hospital bed.");
            return;
        }

        if (isPatientAlreadyAllocated(patientId)) {
            System.out.println("Allocation Failed: Patient ID '" + patientId + "' already has an assigned bed.");
            return;
        }

        displayAvailableBeds();
        System.out.print("Enter Bed ID to allocate (e.g., B01, B05): ");
        String targetBed = scanner.nextLine().trim();

        boolean allocated = false;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (wardBeds[r][c].equalsIgnoreCase(targetBed)) {
                    wardBeds[r][c] = "[" + patientId + "]";
                    System.out.println("Bed " + targetBed.toUpperCase() + " successfully allocated to Patient ID: " + patientId);
                    allocated = true;
                    break;
                }
            }
            if (allocated) break;
        }

        if (!allocated) {
            System.out.println("Allocation Failed: Bed ID was not found or is already occupied.");
        }
    }

    private static void releaseBed() {
        System.out.print("Enter Patient ID or Bed ID (e.g., B01) to release: ");
        String query = scanner.nextLine().trim();

        boolean released = false;
        int bedNumber = 1;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                String originalBedId = String.format("B%02d", bedNumber);

                if (wardBeds[r][c].equalsIgnoreCase("[" + query + "]") || wardBeds[r][c].equalsIgnoreCase(query)) {
                    if (!wardBeds[r][c].startsWith("[")) {
                        System.out.println("Bed " + originalBedId + " is already empty!");
                        return;
                    }
                    wardBeds[r][c] = originalBedId;
                    System.out.println("Bed " + originalBedId + " has been successfully released.");
                    released = true;
                    break;
                }
                bedNumber++;
            }
            if (released) break;
        }

        if (!released) {
            System.out.println("Release Failed: Target patient or occupied bed was not found.");
        }
    }

    private static boolean isWardFull() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (!wardBeds[r][c].startsWith("[")) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isPatientAlreadyAllocated(String patientId) {
        String target = "[" + patientId.toLowerCase() + "]";
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (wardBeds[r][c].toLowerCase().equals(target)) {
                    return true;
                }
            }
        }
        return false;
    }
}

