package com.hospital.factory;

import com.hospital.model.Patient;

public class InitialConsultationDoctor implements Doctor {
    private final String name;

    public InitialConsultationDoctor(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String consult(Patient patient) {
        return patient.getRequiredSpecialty();
    }
}
