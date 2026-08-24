/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.medicarehospitalpatientadmissionsystem;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author mangwane
 */
public class MediCareHospitalPatientAdmissionSystem{

    // Static Inner Patient Class (Resolves scope and instantiation build errors)
    static class Patient {
        private final String patientId;
        private String firstName;
        private String lastName;
        private int age;
        private String gender;
        private String medicalCondition;
        private String patientCategory;

        public Patient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, String patientCategory) {
            this.patientId = patientId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.age = age;
            this.gender = gender;
            this.medicalCondition = medicalCondition;
            this.patientCategory = patientCategory;
        }

        // Getters and Setters
        public String getPatientId() { return patientId; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }
        public String getMedicalCondition() { return medicalCondition; }
        public void setMedicalCondition(String medicalCondition) { this.medicalCondition = medicalCondition; }
        public String getPatientCategory() { return patientCategory; }
        public void setPatientCategory(String patientCategory) { this.patientCategory = patientCategory; }

        public void displayPatientDetails() {
            System.out.println("----------------------------------------");
            System.out.println("Patient ID       : " + patientId);
            System.out.println("Full Name        : " + firstName + " " + lastName);
            System.out.println("Age              : " + age);
            System.out.println("Gender           : " + gender);
            System.out.println("Medical Condition: " + medicalCondition);
            System.out.println("Category         : " + patientCategory);
            System.out.println("----------------------------------------");
        }
    }

    private static final ArrayList<Patient> patientList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        
        while (choice != 6) {
            System.out.println("\n=== MEDICARE HOSPITAL PATIENT MANAGEMENT ===");
            System.out.println("1. Register New Patient");
            System.out.println("2. Search Patient by ID");
            System.out.println("3. Update Patient Details");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Registered Patients");
            System.out.println("6. Exit");
            System.out.print("Enter choice (1-6): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                switch (choice) {
                    case 1 -> registerPatient();
                    case 2 -> searchPatient();
                    case 3 -> updatePatient();
                    case 4 -> deletePatient();
                    case 5 -> displayAllPatients();
                    case 6 -> System.out.println("Exiting Patient Management System...");
                    default -> System.out.println("Invalid choice. Select a menu option from 1 to 6.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    // Helper method to locate patient by ID
    private static Patient findPatientById(String patientId) {
        for (Patient patient : patientList) {
            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }
        return null;
    }

    // 1. Register Patient with Validation against Duplicates
    private static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine().trim();

        if (findPatientById(id) != null) {
            System.out.println("Error: A patient with ID '" + id + "' already exists!");
            return;
        }

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine().trim();

        int age = -1;
        while (age <= 0) {
            System.out.print("Enter Age: ");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                scanner.nextLine(); // Clear buffer
                if (age <= 0) System.out.println("Age must be greater than 0.");
            } else {
                System.out.println("Invalid input. Please enter a valid integer age.");
                scanner.nextLine();
            }
        }

        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine().trim();

        System.out.print("Enter Medical Condition: ");
        String medicalCondition = scanner.nextLine().trim();

        String category = "";
        while (!(category.equalsIgnoreCase("Inpatient") || category.equalsIgnoreCase("Outpatient") || category.equalsIgnoreCase("Emergency"))) {
            System.out.print("Enter Category (Inpatient / Outpatient / Emergency): ");
            category = scanner.nextLine().trim();
            if (!(category.equalsIgnoreCase("Inpatient") || category.equalsIgnoreCase("Outpatient") || category.equalsIgnoreCase("Emergency"))) {
                System.out.println("Invalid category. Must be Inpatient, Outpatient, or Emergency.");
            }
        }

        // Instantiates and adds patient object to dynamic list
        Patient newPatient = new Patient(id, firstName, lastName, age, gender, medicalCondition, category);
        patientList.add(newPatient);
        System.out.println("Patient registered successfully!");
    }

    // 2. Search Patient
    private static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient != null) {
            System.out.println("Patient Found:");
            patient.displayPatientDetails();
        } else {
            System.out.println("No patient found with ID: " + id);
        }
    }

    // 3. Update Patient Details
    private static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient == null) {
            System.out.println("Patient not found!");
            return;
        }

        System.out.print("Enter New First Name (Press Enter to keep current: " + patient.getFirstName() + "): ");
        String input = scanner.nextLine().trim();
        if (!input.isEmpty()) patient.setFirstName(input);

        System.out.print("Enter New Last Name (Press Enter to keep current: " + patient.getLastName() + "): ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) patient.setLastName(input);

        System.out.print("Enter New Age (Press Enter to keep current: " + patient.getAge() + "): ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) {
            try {
                int newAge = Integer.parseInt(input);
                if (newAge > 0) patient.setAge(newAge);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age input. Age left unchanged.");
            }
        }

        System.out.print("Enter New Medical Condition (Press Enter to keep current: " + patient.getMedicalCondition() + "): ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) patient.setMedicalCondition(input);

        System.out.println("Patient details updated successfully!");
    }

    // 4. Delete Patient
    private static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine().trim();
        Patient patient = findPatientById(id);

        if (patient != null) {
            patientList.remove(patient);
            System.out.println("Patient with ID '" + id + "' deleted successfully.");
        } else {
            System.out.println("Cannot delete. Patient ID not found.");
        }
    }

    // 5. Display All Patients
    private static void displayAllPatients() {
        if (patientList.isEmpty()) {
            System.out.println("No registered patients found.");
            return;
        }

        System.out.println("\n=== ALL REGISTERED PATIENTS ===");
        for (Patient patient : patientList) {
            patient.displayPatientDetails();
        }
    }
}