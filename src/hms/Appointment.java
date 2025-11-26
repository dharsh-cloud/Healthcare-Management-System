package hms;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Appointment class linking patient & doctor with status.
 */
public class Appointment {
    public enum Status {
        SCHEDULED, COMPLETED, CANCELLED
    }

    private final String appointmentId;
    private final String patientId;
    private final String doctorId;
    private final LocalDateTime appointmentTime;
    private Status status;
    private String notes;

    public Appointment(String appointmentId, String patientId, String doctorId, LocalDateTime appointmentTime) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentTime = appointmentTime;
        this.status = Status.SCHEDULED;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public Status getStatus() {
        return status;
    }

    public void markCompleted() {
        this.status = Status.COMPLETED;
    }

    public void cancel() {
        this.status = Status.CANCELLED;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        String time = appointmentTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return String.format("Appointment[%s] %s with Doctor[%s] at %s - Status: %s Notes: %s",
                appointmentId, patientId, doctorId, time, status, (notes == null ? "" : notes));
    }
}
