package com.airtribe.meditrack.observer;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.interfaces.AppointmentObserver;


public class ConsoleNotificationObserver implements AppointmentObserver {

    @Override
    public void notify(Appointment appointment) {
        System.out.println(
                "Notification: Appointment "
                    + appointment.getId()
                    + " status changed to "
                    + appointment.getStatus()
        );
    }

}
