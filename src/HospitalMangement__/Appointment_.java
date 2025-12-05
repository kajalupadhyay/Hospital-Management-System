package HospitalMangement__;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Appointment_ {

    static ArrayList<String> patientHistory = new ArrayList<>();
    static String lastLogin = "No previous login found.";

    public static void main(String[] args) {

        ArrayList<Patients> patients = new ArrayList<>();
        ArrayList<Doctors> doctorsList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║        🏥 WELCOME TO CITY HOSPITAL         ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        // ---------- Registration ----------
        System.out.print("Enter a Username: ");
        String registeredUsername = sc.nextLine();
        System.out.print("Enter a Password: ");
        String registeredPassword = sc.nextLine();

        System.out.println("\nRegistration Successful! Please Login to Continue.");

        // ---------- Login ----------
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (!username.equals(registeredUsername) || !password.equals(registeredPassword)) {
            System.out.println(" Invalid Username or Password! Access Denied.");
            sc.close();
            return;
        }

        LocalDateTime loginTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedLogin = loginTime.format(formatter);

        System.out.println("\n Login Successful! Welcome, " + username + "!");
        System.out.println("Last Login Date & Time: " + formattedLogin);
        lastLogin = formattedLogin;

        // Patient Registration
        String choice;
        do {
            System.out.print("Enter Patient Id: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Patient Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Patient Disease: ");
            String disease = sc.nextLine();

            System.out.print("Enter Patient Address: ");
            String address = sc.nextLine();

            patients.add(new Patients(id, name, age, disease, address));

            System.out.print("Do you want to add more patients (yes/no)? ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        // ---------- Doctor List ----------
        doctorsList.add(new Doctors(1, "Dr. Sharma", "Cardiologist", true, "2025-10-12", "10:00 AM - 2:00 PM"));
        doctorsList.add(new Doctors(2, "Dr. Mehta", "Dentist", false, "2025-10-13", "11:00 AM - 3:00 PM"));
        doctorsList.add(new Doctors(3, "Dr. Verma", "Orthopedic", true, "2025-10-12", "9:00 AM - 1:00 PM"));
        doctorsList.add(new Doctors(4, "Dr. Gupta", "Dermatologist", false, "2025-10-14", "12:00 PM - 4:00 PM"));

        // ---------- Main Menu ----------
        while (true) {
            System.out.println("\n╔════════════════════════════════╗");
            System.out.println("║        📋 MAIN MENU             ║");
            System.out.println("╚════════════════════════════════╝");
            System.out.println("1️⃣ Book Appointment");
            System.out.println("2️⃣ View Patient History");
            System.out.println("3️⃣ View Last Login");
            System.out.println("4️⃣ Exit");
            System.out.print("Enter your choice: ");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> bookAppointment(patients, doctorsList, sc);
                case 2 -> viewPatientHistory();
                case 3 -> System.out.println("\n Last Login Date & Time: " + lastLogin);
                case 4 -> {
                    System.out.println("\n Thank you for visiting City Hospital!");
                    System.out.println("Your last login was: " + lastLogin);
                    sc.close();
                    return;
                }
                default -> System.out.println(" Invalid choice! Try again.");
            }
        }
    }

    //  Appointment Booking
    static void bookAppointment(ArrayList<Patients> patients, ArrayList<Doctors> doctorsList, Scanner sc) {
        System.out.print("\nEnter Patient ID to book a doctor: ");
        int patientId = sc.nextInt();
        sc.nextLine();

        Patients selectedPatient = null;
        for (Patients p : patients) {
            if (p.getId() == patientId) {
                selectedPatient = p;
                break;
            }
        }

        if (selectedPatient == null) {
            System.out.println("Patient not found!");
            return;
        }

        //  Show all doctors 
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║       👨‍⚕ AVAILABLE DOCTORS LIST     ║");
        System.out.println("╚════════════════════════════════╝");
        for (Doctors d : doctorsList) {
            String status = d.isAvailable() ? " Available" : " Not Available";
            System.out.println(d.getId() + ". " + d.getName() + " (" + d.getSpecialization() + 
                               ") | Date: " + d.getAvailableDate() + 
                               " | Time: " + d.getAvailableTime() + " | " + status);
        }

        System.out.print("\nEnter Doctor ID to book: ");
        int doctorId = sc.nextInt();
        sc.nextLine();

        Doctors selectedDoctor = null;
        for (Doctors d : doctorsList) {
            if (d.getId() == doctorId && d.isAvailable()) {
                selectedDoctor = d;
                break;
            }
        }

        if (selectedDoctor != null) {
            selectedDoctor.setAvailable(false);
            printAppointment(selectedPatient, selectedDoctor);
            generateBill(selectedPatient, selectedDoctor);
            saveHistory(selectedPatient, selectedDoctor);
        } else {
            System.out.println(" Selected doctor is not available. Please choose another doctor.");
        }
    }

    static void printAppointment(Patients p, Doctors d) {
        System.out.println("\n Booking Confirmed!");
        System.out.println("Patient: " + p.getName());
        System.out.println("Doctor: " + d.getName() + " (" + d.getSpecialization() + ")");
        System.out.println("Date: " + d.getAvailableDate() + " | Time: " + d.getAvailableTime());
    }

    static void generateBill(Patients p, Doctors d) {
        double fees = switch (d.getSpecialization().toLowerCase()) {
            case "cardiologist" -> 800;
            case "dentist" -> 500;
            case "orthopedic" -> 700;
            case "dermatologist" -> 600;
            default -> 400;
        };
        double gst = fees * 0.18;
        double total = fees + gst;

        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║           🧾 BILL DETAILS        ║");
        System.out.println("╚════════════════════════════════╝");
        System.out.println("Patient Name : " + p.getName());
        System.out.println("Doctor Name  : " + d.getName());
        System.out.println("Specialization: " + d.getSpecialization());
        System.out.println("---------------------------------------");
        System.out.println("Consultation Fee : ₹" + fees);
        System.out.println("GST (18%)        : ₹" + gst);
        System.out.println("---------------------------------------");
        System.out.println("Total Amount     : ₹" + total);
        System.out.println("💳 Please pay at reception. Thank you!");
    }

    static void saveHistory(Patients p, Doctors d) {
        String record = "Patient ID: " + p.getId() + ", Name: " + p.getName() +
                        ", Disease: " + p.getDisease() + ", Doctor: " + d.getName() +
                        " (" + d.getSpecialization() + "), Date: " + d.getAvailableDate() +
                        ", Time: " + d.getAvailableTime();
        patientHistory.add(record);
    }

    static void viewPatientHistory() {
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║        📜 PATIENT HISTORY       ║");
        System.out.println("╚════════════════════════════════╝");

        if (patientHistory.isEmpty()) {
            System.out.println("No patient history available yet.");
        } else {
            for (String record : patientHistory) {
                System.out.println(record);
            }
        }
    }
}
