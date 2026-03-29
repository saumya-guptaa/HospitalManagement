package com.hospital.service;

import com.hospital.builder.PatientBuilder;
import com.hospital.model.Patient;
import com.hospital.model.Priority;

/**
 * Handles patient check-in and ID assignment.
 * Uses {@link PatientBuilder} internally (Builder Pattern).
 */
public class Reception {
    private int nextPatientId = 1;
    private long nextSequence = 1;

    public Patient registerPatient(String name, int age, String complaint,
                                   Priority priority, String requiredSpecialty) {
        return new PatientBuilder()
                .patientId(nextPatientId++)
                .name(name)
                .age(age)
                .complaint(complaint)
                .priority(priority)
                .requiredSpecialty(requiredSpecialty)
                .sequenceNumber(nextSequence++)
                .build();
    }
}
