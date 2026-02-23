package com.airtribe.meditrack.entity;

public abstract class Person extends MedicalEntity {
    private final int id;
    private final String name;
    private final int age;

    Person(int id, String name,int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }
}
