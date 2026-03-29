package com.hospital;

import com.hospital.factory.DoctorFactory;
import com.hospital.factory.DoctorFactory.DoctorType;
import com.hospital.factory.Doctor;
import com.hospital.factory.SpecialistDoctor;
import com.hospital.model.Priority;
import com.hospital.model.TreatmentRecord;
import com.hospital.observer.ConsoleEventLogger;
import com.hospital.service.HospitalManagementSystem;
import com.hospital.strategy.PriorityTriageStrategy;

import java.util.List;

public class HospitalManagementDemo {

    public static void main(String[] args) {

        // --- Factory Pattern: create doctors through DoctorFactory ---
        Doctor initialDoctor = DoctorFactory.createDoctor(DoctorType.INITIAL, "Dr. Mehta", null);

        List<SpecialistDoctor> specialists = List.of(
                (SpecialistDoctor) DoctorFactory.createDoctor(DoctorType.SPECIALIST, "Dr. Sharma", "cardiology"),
                (SpecialistDoctor) DoctorFactory.createDoctor(DoctorType.SPECIALIST, "Dr. Iyer", "neurology"),
                (SpecialistDoctor) DoctorFactory.createDoctor(DoctorType.SPECIALIST, "Dr. Khan", "orthopedics"),
                (SpecialistDoctor) DoctorFactory.createDoctor(DoctorType.SPECIALIST, "Dr. Rao", "cardiology")
        );

        // --- Singleton + Strategy Pattern: build system with pluggable triage ---
        HospitalManagementSystem.resetInstance();
        HospitalManagementSystem hms = HospitalManagementSystem.getInstance(
                initialDoctor, specialists, new PriorityTriageStrategy());

        // --- Observer Pattern: attach console logger ---
        hms.addListener(new ConsoleEventLogger());

        // --- Builder Pattern: patients are built via PatientBuilder inside Reception ---
        hms.registerPatient("Aarav",  45, "Chest pain",            Priority.CRITICAL, "cardiology");
        hms.registerPatient("Neha",   32, "Migraine",              Priority.HIGH,     "neurology");
        hms.registerPatient("Ravi",   28, "Fracture in leg",       Priority.MEDIUM,   "orthopedics");
        hms.registerPatient("Sita",   60, "Routine checkup",       Priority.LOW,      "cardiology");
        hms.registerPatient("Vikram", 55, "Severe breathlessness", Priority.CRITICAL, "cardiology");

        System.out.println("\n--- Processing Patients ---");
        hms.processAllPatients();

        System.out.println("\n--- Treatment Records ---");
        for (TreatmentRecord record : hms.getTreatmentRecords()) {
            System.out.println(record);
        }
    }
}
