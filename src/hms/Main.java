package hms;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Simple console UI to interact with HospitalManagementSystem
 */
public class Main {
    private static final HospitalManagementSystem hms = new HospitalManagementSystem();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        seedDemoData();

        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": registerPatientUI(); break;
                case "2": registerDoctorUI(); break;
                case "3": scheduleAppointmentUI(); break;
                case "4": listAllPatientsUI(); break;
                case "5": listAllDoctorsUI(); break;
                case "6": addMedicalRecordUI(); break;
                case "7": listAppointmentsUI(); break;
                case "8": listRecordsForPatientUI(); break;
                case "9": cancelAppointmentUI(); break;
                case "10": completeAppointmentUI(); break;
                case "0": exit = true; break;
                default: System.out.println("Invalid choice. Try again."); break;
            }
        }
        System.out.println("Exiting. Goodbye!");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Hospital Management System ---");
        System.out.println("1. Register Patient");
        System.out.println("2. Register Doctor");
        System.out.println("3. Schedule Appointment");
        System.out.println("4. List Patients");
        System.out.println("5. List Doctors");
        System.out.println("6. Add Medical Record (for patient)");
        System.out.println("7. List Appointments");
        System.out.println("8. List Records for Patient");
        System.out.println("9. Cancel Appointment");
        System.out.println("10. Complete Appointment (mark completed)");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void registerPatientUI() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Contact: ");
        String contact = scanner.nextLine();
        System.out.print("Blood Group: ");
        String blood = scanner.nextLine();

        Patient p = hms.registerPatient(name, age, gender, contact, blood);
        System.out.println("Registered patient: " + p);
    }

    private static void registerDoctorUI() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Contact: ");
        String contact = scanner.nextLine();
        System.out.print("Specialization: ");
        String spec = scanner.nextLine();
        System.out.print("Qualification: ");
        String qual = scanner.nextLine();

        Doctor d = hms.registerDoctor(name, age, gender, contact, spec, qual);
        System.out.println("Registered doctor: " + d);
    }

    private static void scheduleAppointmentUI() {
        System.out.print("Patient ID (e.g., P1001): ");
        String pid = scanner.nextLine();
        System.out.print("Doctor ID (e.g., D2001): ");
        String did = scanner.nextLine();
        System.out.print("Appointment time (yyyy-MM-dd HH:mm) e.g., 2025-11-20 10:30 : ");
        String timeStr = scanner.nextLine();
        LocalDateTime time;
        try {
            time = LocalDateTime.parse(timeStr, dtf);
        } catch (Exception ex) {
            System.out.println("Invalid date format.");
            return;
        }

        Appointment a = hms.scheduleAppointment(pid, did, time);
        if (a == null) {
            System.out.println("Failed to schedule appointment. Either IDs invalid or slot not available.");
        } else {
            System.out.println("Scheduled: " + a);
        }
    }

    private static void addMedicalRecordUI() {
        System.out.print("Patient ID: ");
        String pid = scanner.nextLine();
        System.out.print("Doctor ID: ");
        String did = scanner.nextLine();
        System.out.print("Diagnosis: ");
        String diagnosis = scanner.nextLine();
        System.out.print("Prescription: ");
        String pres = scanner.nextLine();
        System.out.print("Notes: ");
        String notes = scanner.nextLine();

        MedicalRecord r = hms.addMedicalRecord(pid, did, LocalDateTime.now(), diagnosis, pres, notes);
        if (r == null) {
            System.out.println("Failed to add medical record. Check patient/doctor IDs.");
        } else {
            System.out.println("Added record: " + r);
        }
    }

    private static void listAllPatientsUI() {
        List<Patient> patients = hms.listPatients();
        System.out.println("--- Patients ---");
        if (patients.isEmpty()) System.out.println("None");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    private static void listAllDoctorsUI() {
        List<Doctor> doctors = hms.listDoctors();
        System.out.println("--- Doctors ---");
        if (doctors.isEmpty()) System.out.println("None");
        for (Doctor d : doctors) {
            System.out.println(d);
        }
    }

    private static void listAppointmentsUI() {
        List<Appointment> apps = hms.listAppointments();
        System.out.println("--- Appointments ---");
        if (apps.isEmpty()) System.out.println("None");
        for (Appointment a : apps) {
            System.out.println(a);
        }
    }

    private static void listRecordsForPatientUI() {
        System.out.print("Patient ID: ");
        String pid = scanner.nextLine();
        List<MedicalRecord> records = hms.listRecordsForPatient(pid);
        System.out.println("--- Records for " + pid + " ---");
        if (records.isEmpty()) System.out.println("None");
        for (MedicalRecord r : records) {
            System.out.println(r);
        }
    }

    private static void cancelAppointmentUI() {
        System.out.print("Appointment ID: ");
        String aid = scanner.nextLine();
        boolean ok = hms.cancelAppointment(aid);
        System.out.println(ok ? "Appointment cancelled." : "Failed to cancel (invalid id?).");
    }

    private static void completeAppointmentUI() {
        System.out.print("Appointment ID: ");
        String aid = scanner.nextLine();
        System.out.print("Notes for completion: ");
        String notes = scanner.nextLine();
        boolean ok = hms.completeAppointment(aid, notes);
        System.out.println(ok ? "Appointment marked completed." : "Failed to mark (invalid id?).");
    }

    private static void seedDemoData() {
        // Demo doctors
        Doctor d1 = hms.registerDoctor("Dr. A. Kumar", 45, "Male", "9876543210", "Cardiology", "MD");
        Doctor d2 = hms.registerDoctor("Dr. S. Iyer", 38, "Female", "9876501234", "General Medicine", "MBBS, MD");

        // Add some available slots (strings used for lightweight availability)
        d1.addAvailableSlot("2025-11-20 10:00");
        d1.addAvailableSlot("2025-11-20 11:00");
        d2.addAvailableSlot("2025-11-20 10:30");
        d2.addAvailableSlot("2025-11-20 12:00");

        // Demo patients
        Patient p1 = hms.registerPatient("Ravi", 30, "Male", "9000000001", "B+");
        Patient p2 = hms.registerPatient("Meera", 28, "Female", "9000000002", "O-");

        // Schedule a demo appointment
        LocalDateTime t1 = LocalDateTime.parse("2025-11-20 10:00", dtf);
        Appointment a1 = hms.scheduleAppointment(p1.getId(), d1.getId(), t1);
        if (a1 != null) System.out.println("Demo appointment scheduled: " + a1);

        // Add a record
        hms.addMedicalRecord(p1.getId(), d1.getId(), LocalDateTime.now(), "Hypertension",
                "Amlodipine 5mg daily", "Follow-up in 1 month");
    }
}
