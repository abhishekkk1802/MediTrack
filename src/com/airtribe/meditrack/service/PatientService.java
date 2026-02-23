package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.DataStore;

import java.util.List;

public class PatientService implements Searchable<Patient> {

    private final DataStore<Patient> store = new DataStore<>();

    public void addPatient(Patient patient) {
        store.add(patient.getId(), patient);
    }

    public DataStore<Patient> getStore() {
        return store;
    }

    public void updatePatient(Patient patient) {
        store.add(patient.getId(), patient);
    }

    public void removePatient(int patientId) {
        store.remove(patientId);
    }

    public List<Patient> search(String keyword) {
        return store.getAll()
                .stream()
                .filter(d -> d.getName().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }
}
