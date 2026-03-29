package com.hospital.factory;

/**
 * <b>Factory Method Pattern</b> -- centralises creation of {@link Doctor} subtypes
 * so callers never reference concrete classes directly.
 */
public class DoctorFactory {

    public enum DoctorType { INITIAL, SPECIALIST }

    public static Doctor createDoctor(DoctorType type, String name, String specialty) {
        return switch (type) {
            case INITIAL -> new InitialConsultationDoctor(name);
            case SPECIALIST -> new SpecialistDoctor(name, specialty);
        };
    }
}
