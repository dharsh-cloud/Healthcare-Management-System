package hms;

import java.util.ArrayList;
import java.util.List;

/**
 * Patient class extends Person. Has medical records and basic history.
 */
public class Patient extends Person {
    private String bloodGroup;
    private List<MedicalRecord> medicalRecords;

    public Patient(String id, String name, int age, String gender, String contactNumber, String bloodGroup) {
        super(id, name, age, gender, contactNumber);
        this.bloodGroup = bloodGroup;
        this.medicalRecords = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public List<MedicalRecord> getMedicalRecords() {
        return medicalRecords;
    }

    public void addMedicalRecord(MedicalRecord record) {
        if (record != null) {
            medicalRecords.add(record);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " [Blood Group: " + bloodGroup + "]";
    }
}
