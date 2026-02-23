package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

public class Validator {

    public static void nameValidation(String name){
        if(name == null || name.trim().isEmpty()){
            throw new InvalidDataException("Name cannot be Empty");
        }
    }

    public static void ageValidation(int age){
        if(age<=0){
            throw new InvalidDataException("Age should be greater then zero");
        }
    }
}
