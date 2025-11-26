package hms;

import java.util.HashSet;
import java.util.Set;

/**
 * Doctor class extends Person. Keeps specialization and availability.
 */
public class Doctor extends Person {
    private String specialization;
    private String qualification;
    private Set<String> availableSlots; // e.g., "2025-11-20 10:00"

    public Doctor(String id, String name, int age, String gender, String contactNumber,
                  String specialization, String qualification) {
        super(id, name, age, gender, contactNumber);
        this.specialization = specialization;
        this.qualification = qualification;
        this.availableSlots = new HashSet<>();
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public Set<String> getAvailableSlots() {
        return availableSlots;
    }

    public void addAvailableSlot(String slot) {
        availableSlots.add(slot);
    }

    public boolean removeAvailableSlot(String slot) {
        return availableSlots.remove(slot);
    }

    @Override
    public String toString() {
        return super.toString() + " [Dr., " + qualification + ", " + specialization + "]";
    }
}
