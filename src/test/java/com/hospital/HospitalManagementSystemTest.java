package com.hospital;

import com.hospital.factory.DoctorFactory;
import com.hospital.factory.DoctorFactory.DoctorType;
import com.hospital.factory.Doctor;
import com.hospital.factory.SpecialistDoctor;
import com.hospital.model.Patient;
import com.hospital.model.Priority;
import com.hospital.model.TreatmentRecord;
import com.hospital.observer.HospitalEventListener;
import com.hospital.service.HospitalManagementSystem;
import com.hospital.strategy.PriorityTriageStrategy;
import com.hospital.builder.PatientBuilder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HospitalManagementSystemTest {

    private HospitalManagementSystem hms;
    private final List<String> events = new ArrayList<>();

    @BeforeEach
    void setUp() {
        HospitalManagementSystem.resetInstance();
        events.clear();

        Doctor initial = DoctorFactory.createDoctor(DoctorType.INITIAL, "Dr. Test", null);
        List<SpecialistDoctor> specialists = List.of(
                (SpecialistDoctor) DoctorFactory.createDoctor(DoctorType.SPECIALIST, "Dr. Heart", "cardiology"),
                (SpecialistDoctor) DoctorFactory.createDoctor(DoctorType.SPECIALIST, "Dr. Brain", "neurology")
        );

        hms = HospitalManagementSystem.getInstance(initial, specialists, new PriorityTriageStrategy());

        hms.addListener(new HospitalEventListener() {
            @Override public void onPatientRegistered(Patient p) { events.add("REG:" + p.getName()); }
            @Override public void onPatientProcessed(TreatmentRecord r) { events.add("PROC:" + r.getPatientName()); }
            @Override public void onNoSpecialistAvailable(Patient p, String s) { events.add("WAIT:" + p.getName()); }
        });
    }

    @Test
    void testPatientBuilder() {
        Patient p = new PatientBuilder()
                .patientId(1).name("Alice").age(30)
                .complaint("Headache").priority(Priority.HIGH)
                .requiredSpecialty("neurology").sequenceNumber(1)
                .build();

        assertEquals("Alice", p.getName());
        assertEquals(Priority.HIGH, p.getPriority());
    }

    @Test
    void testBuilderValidation() {
        assertThrows(IllegalStateException.class, () ->
                new PatientBuilder().patientId(1).age(25).complaint("x")
                        .requiredSpecialty("cardiology").sequenceNumber(1).build());
    }

    @Test
    void testDoctorFactory() {
        Doctor initial = DoctorFactory.createDoctor(DoctorType.INITIAL, "Dr. A", null);
        Doctor specialist = DoctorFactory.createDoctor(DoctorType.SPECIALIST, "Dr. B", "cardiology");

        assertInstanceOf(com.hospital.factory.InitialConsultationDoctor.class, initial);
        assertInstanceOf(SpecialistDoctor.class, specialist);
    }

    @Test
    void testCriticalPatientProcessedFirst() {
        hms.registerPatient("Low", 25, "Cough", Priority.LOW, "cardiology");
        hms.registerPatient("Critical", 50, "Heart attack", Priority.CRITICAL, "cardiology");

        TreatmentRecord first = hms.processNextPatient();

        assertNotNull(first);
        assertEquals("Critical", first.getPatientName());
    }

    @Test
    void testObserverNotifications() {
        hms.registerPatient("Bob", 40, "Chest", Priority.HIGH, "cardiology");
        hms.processAllPatients();

        assertTrue(events.contains("REG:Bob"));
        assertTrue(events.contains("PROC:Bob"));
    }

    @Test
    void testNoSpecialistAvailableNotifiesObserver() {
        hms.registerPatient("Eve", 35, "Broken arm", Priority.MEDIUM, "orthopedics");
        hms.processAllPatients();

        assertTrue(events.contains("WAIT:Eve"));
    }

    @Test
    void testSingletonReturnsSameInstance() {
        Doctor d = DoctorFactory.createDoctor(DoctorType.INITIAL, "Dr. X", null);
        HospitalManagementSystem hms2 = HospitalManagementSystem.getInstance(d, List.of(), new PriorityTriageStrategy());
        assertSame(hms, hms2);
    }

    @Test
    void testProcessAllPatientsEmptiesQueue() {
        hms.registerPatient("A", 20, "Flu", Priority.LOW, "cardiology");
        hms.registerPatient("B", 30, "Migraine", Priority.HIGH, "neurology");
        hms.processAllPatients();

        assertEquals(2, hms.getTreatmentRecords().size());
    }
}
