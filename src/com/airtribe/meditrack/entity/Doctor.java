package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.enums.Specialization;

public class Doctor extends Person{

    private final Specialization specialization;
    private final Double consultationCharges;

    public Doctor(int id, String name, int age, double consultationCharges, Specialization specialization) {
        super(id,name, age);
        this.consultationCharges = consultationCharges;
        this.specialization = specialization;
    }

    public Double getConsultationCharges(){
        return consultationCharges;
    }

    public Specialization getSpecialization(){
        return specialization;
    }

    @Override
    public String getSummary() {
        return "Doctor[" + getName() + ", " + specialization + "]";
    }
}
