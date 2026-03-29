package com.hospital.builder;

import com.hospital.model.Patient;
import com.hospital.model.Priority;

/**
 * <b>Builder Pattern</b> -- fluent API for constructing {@link Patient} instances
 * without requiring a constructor with seven positional arguments.
 */
public class PatientBuilder {
    private int patientId;
    private String name;
    private int age;
    private String complaint;
    private Priority priority = Priority.LOW;
    private String requiredSpecialty;
    private long sequenceNumber;

    public PatientBuilder patientId(int patientId) {
        this.patientId = patientId;
        return this;
    }

    public PatientBuilder name(String name) {
        this.name = name;
        return this;
    }

    public PatientBuilder age(int age) {
        this.age = age;
        return this;
    }

    public PatientBuilder complaint(String complaint) {
        this.complaint = complaint;
        return this;
    }

    public PatientBuilder priority(Priority priority) {
        this.priority = priority;
        return this;
    }

    public PatientBuilder requiredSpecialty(String requiredSpecialty) {
        this.requiredSpecialty = requiredSpecialty;
        return this;
    }

    public PatientBuilder sequenceNumber(long sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
        return this;
    }

    public Patient build() {
        if (name == null || name.isBlank()) {
            throw new IllegalStateException("Patient name is required");
        }
        if (requiredSpecialty == null || requiredSpecialty.isBlank()) {
            throw new IllegalStateException("Required specialty is required");
        }
        return new Patient(patientId, name, age, complaint, priority, requiredSpecialty, sequenceNumber);
    }
}
