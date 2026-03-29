package com.hospital.observer;

import com.hospital.model.Patient;
import com.hospital.model.TreatmentRecord;

/**
 * Concrete observer that logs hospital events to the console.
 */
public class ConsoleEventLogger implements HospitalEventListener {

    @Override
    public void onPatientRegistered(Patient patient) {
        System.out.println("[REGISTERED] ID=" + patient.getPatientId()
                + " | " + patient.getName()
                + " | Priority=" + patient.getPriority());
    }

    @Override
    public void onPatientProcessed(TreatmentRecord record) {
        System.out.println("[PROCESSED]  " + record.getPatientName()
                + " -> " + record.getSpecialistDoctor());
    }

    @Override
    public void onNoSpecialistAvailable(Patient patient, String specialty) {
        System.out.println("[WAITING]    No specialist for '" + specialty
                + "'. Patient " + patient.getName() + " is waiting.");
    }
}
