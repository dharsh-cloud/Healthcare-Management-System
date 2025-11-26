package hms;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MedicalRecord: a simple record with notes, diagnosis, prescriptions, and timestamp.
 */
public class MedicalRecord {
    private final String recordId;
    private final String patientId;
    private final String doctorId;
    private final LocalDateTime timestamp;
    private final String diagnosis;
    private final String prescription;
    private final String notes;

    public MedicalRecord(String recordId, String patientId, String doctorId,
                         LocalDateTime timestamp, String diagnosis, String prescription, String notes) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.timestamp = timestamp;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.notes = notes;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getPrescription() {
        return prescription;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public String toString() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return String.format("Record[%s] on %s by Doctor[%s] Diagnosis: %s Prescription: %s Notes: %s",
                recordId, time, doctorId, diagnosis, prescription, notes);
    }
}
