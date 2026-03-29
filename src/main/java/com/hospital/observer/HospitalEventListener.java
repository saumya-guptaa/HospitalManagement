package com.hospital.observer;

import com.hospital.model.Patient;
import com.hospital.model.TreatmentRecord;

/**
 * <b>Observer Pattern</b> -- subscribers implement this interface to
 * receive notifications about hospital events without coupling to the
 * core service.
 */
public interface HospitalEventListener {
    void onPatientRegistered(Patient patient);
    void onPatientProcessed(TreatmentRecord record);
    void onNoSpecialistAvailable(Patient patient, String specialty);
}
