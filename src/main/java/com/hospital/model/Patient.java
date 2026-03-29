package com.hospital.model;

/**
 * Immutable patient record. Instances are created exclusively
 * through {@link com.hospital.builder.PatientBuilder}.
 */
public class Patient {
    private final int patientId;
    private final String name;
    private final int age;
    private final String complaint;
    private final Priority priority;
    private final String requiredSpecialty;
    private final long sequenceNumber;

    public Patient(int patientId, String name, int age, String complaint,
                   Priority priority, String requiredSpecialty, long sequenceNumber) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.complaint = complaint;
        this.priority = priority;
        this.requiredSpecialty = requiredSpecialty;
        this.sequenceNumber = sequenceNumber;
    }

    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getComplaint() { return complaint; }
    public Priority getPriority() { return priority; }
    public String getRequiredSpecialty() { return requiredSpecialty; }
    public long getSequenceNumber() { return sequenceNumber; }

    @Override
    public String toString() {
        return "Patient{id=" + patientId + ", name='" + name + "', priority=" + priority + "}";
    }
}
