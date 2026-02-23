package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.interfaces.AppointmentObserver;
import com.airtribe.meditrack.util.DataStore;

import java.util.ArrayList;
import java.util.List;

public class AppointmentService {

    private final DataStore<Appointment> store = new DataStore<>();
    private final List<AppointmentObserver>  observers = new ArrayList<>();

    public void create(Appointment appointment) {
        store.add(appointment.getId(), appointment);
    }

    public void cancel(int id) {
        Appointment a = store.get(id);
        if (a == null)
            throw new AppointmentNotFoundException("Appointment not found");
        a.cancel();
        notifyObservers(a);
    }

    public DataStore<Appointment> getStore() {
        return store;
    }

    public Appointment getAppointment(int id) {
        return store.get(id);
    }

    public void addObserver(AppointmentObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Appointment appointment) {
        for (AppointmentObserver observer : observers) {
            observer.notify(appointment);
        }
    }
}
