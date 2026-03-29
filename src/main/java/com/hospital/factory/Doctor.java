package com.hospital.factory;

import com.hospital.model.Patient;

/**
 * Common abstraction for all doctor types, consumed by {@link DoctorFactory}.
 */
public interface Doctor {
    String getName();
    String consult(Patient patient);
}
