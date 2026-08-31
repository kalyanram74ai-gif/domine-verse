package com.domainverse.event;

import java.time.LocalDateTime;

public class AppointmentBookedEvent {
    private final Long appointmentId;
    private final Long patientId;
    private final Long doctorId;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public AppointmentBookedEvent(Long appointmentId, Long patientId, Long doctorId) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
    }

    public Long getAppointmentId() { return appointmentId; }
    public Long getPatientId() { return patientId; }
    public Long getDoctorId() { return doctorId; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
