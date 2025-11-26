package hms;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Core manager for patients, doctors, appointments and medical records.
 * Demonstrates modular design and encapsulation.
 */
public class HospitalManagementSystem {
    private final Map<String, Patient> patients;
    private final Map<String, Doctor> doctors;
    private final Map<String, Appointment> appointments;
    private final Map<String, MedicalRecord> medicalRecords;

    // Simple counters to create unique IDs (in-memory)
    private int patientCounter = 1000;
    private int doctorCounter = 2000;
    private int appointmentCounter = 3000;
    private int recordCounter = 4000;

    public HospitalManagementSystem() {
        patients = new HashMap<>();
        doctors = new HashMap<>();
        appointments = new HashMap<>();
        medicalRecords = new HashMap<>();
    }

    // ---------------- Patients ----------------
    public Patient registerPatient(String name, int age, String gender, String contact, String bloodGroup) {
        String id = "P" + (++patientCounter);
        Patient p = new Patient(id, name, age, gender, contact, bloodGroup);
        patients.put(id, p);
        return p;
    }

    public Patient getPatientById(String id) {
        return patients.get(id);
    }

    public List<Patient> listPatients() {
        return new ArrayList<>(patients.values());
    }

    public boolean removePatient(String id) {
        return patients.remove(id) != null;
    }

    // ---------------- Doctors ----------------
    public Doctor registerDoctor(String name, int age, String gender, String contact,
                                 String specialization, String qualification) {
        String id = "D" + (++doctorCounter);
        Doctor d = new Doctor(id, name, age, gender, contact, specialization, qualification);
        doctors.put(id, d);
        return d;
    }

    public Doctor getDoctorById(String id) {
        return doctors.get(id);
    }

    public List<Doctor> listDoctors() {
        return new ArrayList<>(doctors.values());
    }

    public boolean removeDoctor(String id) {
        return doctors.remove(id) != null;
    }

    // ---------------- Appointments ----------------
    public Appointment scheduleAppointment(String patientId, String doctorId, LocalDateTime time) {
        // validation
        Patient p = patients.get(patientId);
        Doctor d = doctors.get(doctorId);
        if (p == null || d == null) return null;

        String slotKey = time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        // optionally check availability slot in doctor
        // For now we'll proceed if slot not occupied by an appointment for the doctor
        for (Appointment a : appointments.values()) {
            if (a.getDoctorId().equals(doctorId) && a.getAppointmentTime().equals(time)
                && a.getStatus() == Appointment.Status.SCHEDULED) {
                // slot clash
                return null;
            }
        }
        String id = "A" + (++appointmentCounter);
        Appointment app = new Appointment(id, patientId, doctorId, time);
        appointments.put(id, app);
        // optionally remove doctor's available slot if it exists
        d.removeAvailableSlot(slotKey);
        return app;
    }

    public boolean cancelAppointment(String appointmentId) {
        Appointment a = appointments.get(appointmentId);
        if (a == null) return false;
        a.cancel();
        // optionally add slot back to doctor
        Doctor d = doctors.get(a.getDoctorId());
        if (d != null) {
            String slotKey = a.getAppointmentTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            d.addAvailableSlot(slotKey);
        }
        return true;
    }

    public boolean completeAppointment(String appointmentId, String notes) {
        Appointment a = appointments.get(appointmentId);
        if (a == null) return false;
        a.markCompleted();
        a.setNotes(notes);
        return true;
    }

    public List<Appointment> listAppointments() {
        return new ArrayList<>(appointments.values());
    }

    public List<Appointment> listAppointmentsByPatient(String patientId) {
        List<Appointment> out = new ArrayList<>();
        for (Appointment a : appointments.values()) {
            if (a.getPatientId().equals(patientId)) out.add(a);
        }
        return out;
    }

    public List<Appointment> listAppointmentsByDoctor(String doctorId) {
        List<Appointment> out = new ArrayList<>();
        for (Appointment a : appointments.values()) {
            if (a.getDoctorId().equals(doctorId)) out.add(a);
        }
        return out;
    }

    // ---------------- Medical Records ----------------
    public MedicalRecord addMedicalRecord(String patientId, String doctorId,
                                          LocalDateTime when, String diagnosis, String prescription, String notes) {
        if (!patients.containsKey(patientId) || !doctors.containsKey(doctorId)) return null;
        String id = "R" + (++recordCounter);
        MedicalRecord record = new MedicalRecord(id, patientId, doctorId, when, diagnosis, prescription, notes);
        medicalRecords.put(id, record);
        // add to patient's history
        patients.get(patientId).addMedicalRecord(record);
        return record;
    }

    public List<MedicalRecord> listRecordsForPatient(String patientId) {
        Patient p = patients.get(patientId);
        if (p == null) return Collections.emptyList();
        return new ArrayList<>(p.getMedicalRecords());
    }

    // ---------------- Utilities ----------------
    public List<Person> listAllPeoplePolymorphic() {
        List<Person> all = new ArrayList<>();
        all.addAll(patients.values());
        all.addAll(doctors.values());
        return all;
    }
}
