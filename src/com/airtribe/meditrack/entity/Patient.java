package com.airtribe.meditrack.entity;

public class Patient extends Person implements Cloneable{

    public Patient(int id, String name, int age){
        super(id, name, age);
    }

    public Patient clone() throws CloneNotSupportedException {
        return (Patient) super.clone();
    }

    @Override
    public String getSummary() {
        return "Patient[" + getName() + "]";
    }
}
