package model;

import java.time.LocalDateTime;

public class Bill {
    private int id;
    private int appointmentId;
    private int doctorId;
    private int patientId;
    private double doctorFee;
    private double prescriptionFee;
    private double totalAmount;
    private LocalDateTime createdAt;

    // Getters
    public int getId() {
        return id;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public int getPatientId() {
        return patientId;
    }

    public double getDoctorFee() {
        return doctorFee;
    }

    public double getPrescriptionFee() {
        return prescriptionFee;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public void setDoctorFee(double doctorFee) {
        this.doctorFee = doctorFee;
    }

    public void setPrescriptionFee(double prescriptionFee) {
        this.prescriptionFee = prescriptionFee;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
