package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.enums.AppointmentStatus;

public class Appointment implements Cloneable{
    private final int id;
    private final Doctor doctor;
    private final Patient patient;
    private AppointmentStatus status;

    public Appointment(int id, Doctor doctor, Patient patient){
        this.id = id;
        this.doctor = doctor;
        this.status = AppointmentStatus.PENDING;
        this.patient = patient;
    }

    public int getId(){
        return id;
    }

    public Doctor getDoctor(){
        return doctor;
    }

    public Patient getPatient(){
        return patient;
    }

    public AppointmentStatus getStatus(){
        return status;
    }

    public void cancel(){
        status = AppointmentStatus.CANCELLED;
    }

    @Override
    public Appointment clone() {
        try {
            return (Appointment) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
