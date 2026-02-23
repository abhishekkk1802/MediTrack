package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.DataStore;

import java.util.List;

public class DoctorService implements Searchable<Doctor> {

    private final DataStore<Doctor> store = new DataStore<>();

    public void addDoctor(Doctor doctor) {
        store.add(doctor.getId(), doctor);
    }

    public DataStore<Doctor> getStore() {
        return store;
    }

    public void updateDoctor(Doctor doctor) {
        store.add(doctor.getId(), doctor);
    }

    public void removeDoctor(int doctorId) {
        store.remove(doctorId);
    }

    public List<Doctor> search(String keyword) {
        return store.getAll()
                .stream()
                .filter(d -> d.getName().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }

}
