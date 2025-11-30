package model;

public class Appointment {

    private int id;
    private int doctorId;
    private String doctorName;
    private String patientName;
    private String date;
    private String time;
    private String status;

    // Constructor for INSERT (no id, no doctorName)
    public Appointment(int doctorId, String patientName, String date, String time, String status) {
        this.doctorId = doctorId;
        this.patientName = patientName;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    // Constructor for SELECT (with id + doctorName)
    public Appointment(int id, int doctorId, String doctorName, String patientName,
                       String date, String time, String status) {
        this.id = id;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.patientName = patientName;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
