package com.hospital.model;

public class TreatmentRecord {
    private final int patientId;
    private final String patientName;
    private final String initialDoctor;
    private final String specialistDoctor;
    private final String complaint;
    private final String priority;
    private final String consultationTime;
    private final String notes;

    public TreatmentRecord(int patientId, String patientName, String initialDoctor,
                           String specialistDoctor, String complaint, String priority,
                           String consultationTime, String notes) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.initialDoctor = initialDoctor;
        this.specialistDoctor = specialistDoctor;
        this.complaint = complaint;
        this.priority = priority;
        this.consultationTime = consultationTime;
        this.notes = notes;
    }

    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public String getInitialDoctor() { return initialDoctor; }
    public String getSpecialistDoctor() { return specialistDoctor; }
    public String getComplaint() { return complaint; }
    public String getPriority() { return priority; }
    public String getConsultationTime() { return consultationTime; }
    public String getNotes() { return notes; }

    @Override
    public String toString() {
        return "TreatmentRecord{" +
                "patientId=" + patientId +
                ", patientName='" + patientName + '\'' +
                ", initialDoctor='" + initialDoctor + '\'' +
                ", specialistDoctor='" + specialistDoctor + '\'' +
                ", complaint='" + complaint + '\'' +
                ", priority='" + priority + '\'' +
                ", consultationTime='" + consultationTime + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
