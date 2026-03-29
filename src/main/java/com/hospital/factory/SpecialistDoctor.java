package com.hospital.factory;

import com.hospital.model.Patient;

public class SpecialistDoctor implements Doctor {
    private final String name;
    private final String specialty;

    public SpecialistDoctor(String name, String specialty) {
        this.name = name;
        this.specialty = specialty.toLowerCase();
    }

    @Override
    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }

    @Override
    public String consult(Patient patient) {
        return "Treatment started by " + name + " (" + specialty + ") for " + patient.getName();
    }
}
