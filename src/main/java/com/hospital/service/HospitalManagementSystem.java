package com.hospital.service;

import com.hospital.factory.Doctor;
import com.hospital.factory.SpecialistDoctor;
import com.hospital.model.Patient;
import com.hospital.model.Priority;
import com.hospital.model.TreatmentRecord;
import com.hospital.observer.HospitalEventListener;
import com.hospital.strategy.TriageStrategy;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * <b>Singleton Pattern</b> -- single system-wide instance accessed via
 * {@link #getInstance(Doctor, List, TriageStrategy)}.
 * <p>
 * Integrates every other pattern:
 * <ul>
 *   <li>Builder   -- patient creation delegated to {@link Reception}</li>
 *   <li>Factory   -- doctors created through {@link com.hospital.factory.DoctorFactory}</li>
 *   <li>Strategy  -- pluggable {@link TriageStrategy} for the waiting queue</li>
 *   <li>Observer  -- registered {@link HospitalEventListener}s are notified of events</li>
 * </ul>
 */
public class HospitalManagementSystem {

    private static volatile HospitalManagementSystem instance;

    private final Reception reception;
    private final Doctor initialDoctor;
    private final Map<String, Queue<SpecialistDoctor>> specialistsBySpecialty;
    private final PriorityQueue<Patient> waitingQueue;
    private final List<TreatmentRecord> treatmentRecords;
    private final List<HospitalEventListener> listeners;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private HospitalManagementSystem(Doctor initialDoctor, List<SpecialistDoctor> specialists,
                                     TriageStrategy triageStrategy) {
        this.reception = new Reception();
        this.initialDoctor = initialDoctor;
        this.treatmentRecords = new ArrayList<>();
        this.listeners = new ArrayList<>();
        this.waitingQueue = new PriorityQueue<>(triageStrategy);

        this.specialistsBySpecialty = new HashMap<>();
        for (SpecialistDoctor doc : specialists) {
            specialistsBySpecialty
                    .computeIfAbsent(doc.getSpecialty(), k -> new LinkedList<>())
                    .offer(doc);
        }
    }

    public static HospitalManagementSystem getInstance(Doctor initialDoctor,
                                                        List<SpecialistDoctor> specialists,
                                                        TriageStrategy triageStrategy) {
        if (instance == null) {
            synchronized (HospitalManagementSystem.class) {
                if (instance == null) {
                    instance = new HospitalManagementSystem(initialDoctor, specialists, triageStrategy);
                }
            }
        }
        return instance;
    }

    /** Resets the singleton -- intended for testing only. */
    public static void resetInstance() {
        synchronized (HospitalManagementSystem.class) {
            instance = null;
        }
    }

    public void addListener(HospitalEventListener listener) {
        listeners.add(listener);
    }

    public Patient registerPatient(String name, int age, String complaint,
                                   Priority priority, String requiredSpecialty) {
        Patient patient = reception.registerPatient(name, age, complaint, priority, requiredSpecialty);
        waitingQueue.offer(patient);
        listeners.forEach(l -> l.onPatientRegistered(patient));
        return patient;
    }

    private SpecialistDoctor getNextSpecialist(String specialty) {
        Queue<SpecialistDoctor> queue = specialistsBySpecialty.get(specialty.toLowerCase());
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        SpecialistDoctor doctor = queue.poll();
        queue.offer(doctor);
        return doctor;
    }

    public TreatmentRecord processNextPatient() {
        if (waitingQueue.isEmpty()) {
            System.out.println("No patients in queue.");
            return null;
        }

        Patient patient = waitingQueue.poll();
        String specialtyNeeded = initialDoctor.consult(patient);

        SpecialistDoctor specialist = getNextSpecialist(specialtyNeeded);
        if (specialist == null) {
            listeners.forEach(l -> l.onNoSpecialistAvailable(patient, specialtyNeeded));
            return null;
        }

        String treatmentNotes = specialist.consult(patient);

        TreatmentRecord record = new TreatmentRecord(
                patient.getPatientId(),
                patient.getName(),
                initialDoctor.getName(),
                specialist.getName(),
                patient.getComplaint(),
                patient.getPriority().name(),
                LocalDateTime.now().format(formatter),
                treatmentNotes
        );

        treatmentRecords.add(record);
        listeners.forEach(l -> l.onPatientProcessed(record));
        return record;
    }

    public void processAllPatients() {
        while (!waitingQueue.isEmpty()) {
            processNextPatient();
        }
    }

    public List<TreatmentRecord> getTreatmentRecords() {
        return Collections.unmodifiableList(treatmentRecords);
    }
}
