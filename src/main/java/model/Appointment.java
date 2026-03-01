package model;

import java.sql.Date;
import java.sql.Time;

public class Appointment {
    private int id;
    private int doctorId;
    private int patientId;
    private Date date;
    private Time time;
    private String notes;

    // New fields added to fix your JSP errors
    private String doctorName;
    private String specialization;
    private String status;

    // Getters and Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public Time getTime() { return time; }
    public void setTime(Time time) { this.time = time; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    // New getters and setters for doctorName, specialization, and status
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // Convenience methods for JSP: getAppointmentDate and getAppointmentTime
    // You can also change your JSP to use getDate() and getTime() directly.
    public Date getAppointmentDate() {
        return getDate();
    }

    public Time getAppointmentTime() {
        return getTime();
    }
}
