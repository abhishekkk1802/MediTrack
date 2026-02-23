package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.factory.BillFactory;
import com.airtribe.meditrack.observer.ConsoleNotificationObserver;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.IdGenerator;

import java.util.Scanner;

public class Main {

  private static final DoctorService doctorService = new DoctorService();
  private static final PatientService patientService = new PatientService();
  private static final AppointmentService appointmentService = new AppointmentService();

  private static final Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {

    appointmentService.addObserver(new ConsoleNotificationObserver());

    while (true) {
      printMenu();
      int choice = scanner.nextInt();
      scanner.nextLine(); // consume newline

      switch (choice) {
        case 1 -> addDoctor();
        case 2 -> viewDoctors();
        case 3 -> addPatient();
        case 4 -> viewPatients();
        case 5 -> createAppointment();
        case 6 -> viewAppointments();
        case 7 -> cancelAppointment();
        case 8 -> generateBill();
        case 9 -> searchDoctor();
        case 10 -> searchPatient();
        case 0 -> {
          System.out.println("Exiting MediTrack. Thank you!");
          System.exit(0);
        }
        default -> System.out.println("Invalid choice. Try again.");
      }
    }
  }

  private static void printMenu() {
    System.out.println("\n===== MEDITRACK MENU =====");
    System.out.println("1. Add Doctor");
    System.out.println("2. View Doctors");
    System.out.println("3. Add Patient");
    System.out.println("4. View Patients");
    System.out.println("5. Create Appointment");
    System.out.println("6. View Appointments");
    System.out.println("7. Cancel Appointment");
    System.out.println("8. Generate Bill");
    System.out.println("9. Search Doctor");
    System.out.println("10. Search Patient");
    System.out.println("0. Exit");
    System.out.print("Enter choice: ");
  }

  // ---------------- DOCTOR ----------------

  private static void addDoctor() {
    System.out.print("Enter doctor name: ");
    String name = scanner.nextLine();

    System.out.print("Enter age: ");
    int age = scanner.nextInt();

    System.out.println("Select specialization:");
    for (Specialization s : Specialization.values()) {
      System.out.println(s.ordinal() + ". " + s);
    }
    int specChoice = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter consultation fee: ");
    double fee = scanner.nextDouble();

    Doctor doctor = new Doctor(
                IdGenerator.getInstance().nextId(),
                name,
                age,
            fee,
            Specialization.values()[specChoice]
        );

    doctorService.addDoctor(doctor);
    System.out.println("Doctor added successfully.");
  }

  private static void viewDoctors() {
    doctorService.getStore()
            .getAll()
            .forEach(d -> System.out.println(d.getSummary()));
  }

  // ---------------- PATIENT ----------------

  private static void addPatient() {
    System.out.print("Enter patient name: ");
    String name = scanner.nextLine();

    System.out.print("Enter age: ");
    int age = scanner.nextInt();
    scanner.nextLine();

    Patient patient = new Patient(
            IdGenerator.getInstance().nextId(),
            name,
            age
    );

    patientService.addPatient(patient);
    System.out.println("Patient added successfully.");
  }

  private static void viewPatients() {
    patientService.getStore()
            .getAll()
            .forEach(p -> System.out.println(p.getSummary()));
  }

  // ---------------- APPOINTMENT ----------------

  private static void createAppointment() {
    System.out.print("Enter doctor ID: ");
    int doctorId = scanner.nextInt();

    System.out.print("Enter patient ID: ");
    int patientId = scanner.nextInt();
    scanner.nextLine();

    Doctor doctor = doctorService.getStore().get(doctorId);
    Patient patient = patientService.getStore().get(patientId);

    if (doctor == null || patient == null) {
      System.out.println("Invalid doctor or patient ID.");
      return;
    }

    Appointment appointment = new Appointment(
            IdGenerator.getInstance().nextId(),
            doctor,
            patient
    );

    appointmentService.create(appointment);
    System.out.println("Appointment created. Status: " + appointment.getStatus());
  }

  private static void viewAppointments() {
    appointmentService.getStore()
            .getAll()
            .forEach(a ->
                    System.out.println(
                            "Appointment ID: " + a.getId() +
                                    ", Doctor: " + a.getDoctor().getName() +
                                    ", Patient: " + a.getPatient().getName() +
                                    ", Status: " + a.getStatus()
                    )
            );
  }

  private static void cancelAppointment() {
    System.out.print("Enter appointment ID to cancel: ");
    int id = scanner.nextInt();
    scanner.nextLine();

    try {
      appointmentService.cancel(id);
      System.out.println("Appointment cancelled.");
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  // ---------------- BILLING ----------------

  private static void generateBill() {
    System.out.print("Enter consultation amount: ");
    double amount = scanner.nextDouble();
    scanner.nextLine();

    System.out.println("Select Bill Type: REGULAR / INSURANCE");
    String type = scanner.nextLine();

    Bill bill = BillFactory.createBill(type, amount);
    System.out.println("Total Bill: " + bill.generateBill());

    double total = bill.generateBill();

    System.out.println("Total bill (with tax): " + total);
  }

  // ---------------- SEARCH ----------------

  private static void searchDoctor() {
    System.out.print("Enter keyword to search doctor: ");
    String keyword = scanner.nextLine();

    doctorService.getStore()
            .getAll()
            .stream()
            .filter(d -> d.getName().toLowerCase().contains(keyword.toLowerCase()))
            .forEach(d -> System.out.println(d.getSummary()));
  }

  private static void searchPatient() {
    System.out.print("Enter keyword to search patient: ");
    String keyword = scanner.nextLine();

    patientService.getStore()
            .getAll()
            .stream()
            .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
            .forEach(p -> System.out.println(p.getSummary()));
  }
}
