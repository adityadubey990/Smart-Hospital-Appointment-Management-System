package hospital.service;

import hospital.model.Appointment;
import hospital.model.Doctor;
import hospital.model.Patient;
import hospital.util.DataStore;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();

    private int nextAppointmentId = 5001;

    // Book an appointment
    public void bookAppointment(
            int patientId,
            int doctorId,
            LocalDate date,
            LocalTime time) {

        Optional<Patient> patientOptional =
                Optional.ofNullable(DataStore.PATIENTS.get(patientId));

        Optional<Doctor> doctorOptional =
                DataStore.DOCTORS.stream()
                        .filter(doctor -> doctor.id() == doctorId)
                        .findFirst();

        // Validate patient
        if (patientOptional.isEmpty()) {
            System.out.println("Patient not found with ID: " + patientId);
            return;
        }

        // Validate doctor
        if (doctorOptional.isEmpty()) {
            System.out.println("Doctor not found with ID: " + doctorId);
            return;
        }

        Patient patient = patientOptional.get();
        Doctor doctor = doctorOptional.get();

        // Prevent duplicate booking
        boolean alreadyBooked = appointments.stream()
                .anyMatch(appointment ->
                        appointment.doctor().id() == doctorId
                                && appointment.date().equals(date)
                                && appointment.time().equals(time)
                                && appointment.status().equals("BOOKED")
                );

        if (alreadyBooked) {
            System.out.println(
                    "Doctor is already booked for this date and time."
            );
            return;
        }

        // Automatically use doctor's consultation fee
        double fee = doctor.fee();

        Appointment appointment = new Appointment(
                nextAppointmentId++,
                patient,
                doctor,
                date,
                time,
                fee,
                "BOOKED"
        );

        appointments.add(appointment);

        System.out.println("\n========== CONFIRMATION ==========");
        System.out.println("Appointment ID : " + appointment.appointmentId());
        System.out.println("Patient Name   : " + patient.name());
        System.out.println("Doctor Name    : " + doctor.name());
        System.out.println("Appointment    : " + date);
        System.out.println("Time           : " + time);
        System.out.println("Consultation Fee: Rs." + fee);
        System.out.println("Status         : " + appointment.status());
        System.out.println("\nAppointment booked successfully!");
    }


    // Display all appointments
    public void displayAllAppointments() {

        System.out.println("\n========== ALL APPOINTMENTS ==========");

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        appointments.forEach(System.out::println);
    }


    // Search appointment by ID
    public void searchAppointmentById(int appointmentId) {

        System.out.println("\n========== SEARCH APPOINTMENT ==========");

        Optional<Appointment> appointment = appointments.stream()
                .filter(a -> a.appointmentId() == appointmentId)
                .findFirst();

        appointment.ifPresentOrElse(
                System.out::println,
                () -> System.out.println(
                        "Appointment not found with ID: " + appointmentId
                )
        );
    }


    // Cancel appointment
    public void cancelAppointment(int appointmentId) {

        System.out.println("\n========== CANCEL APPOINTMENT ==========");

        Optional<Appointment> appointmentOptional = appointments.stream()
                .filter(a -> a.appointmentId() == appointmentId)
                .findFirst();

        if (appointmentOptional.isEmpty()) {
            System.out.println(
                    "Appointment not found with ID: " + appointmentId
            );
            return;
        }

        Appointment appointment = appointmentOptional.get();

        if (appointment.status().equals("CANCELLED")) {
            System.out.println("Appointment is already cancelled.");
            return;
        }

        Appointment cancelledAppointment = new Appointment(
                appointment.appointmentId(),
                appointment.patient(),
                appointment.doctor(),
                appointment.date(),
                appointment.time(),
                appointment.fee(),
                "CANCELLED"
        );

        appointments.remove(appointment);
        appointments.add(cancelledAppointment);

        System.out.println(
                "Appointment " + appointmentId +
                " cancelled successfully."
        );
    }


    // Display today's appointments
    public void displayTodaysAppointments() {

        System.out.println("\n========== TODAY'S APPOINTMENTS ==========");

        LocalDate today = LocalDate.now();

        appointments.stream()
                .filter(appointment ->
                        appointment.date().equals(today))
                .forEach(System.out::println);
    }
    // Return all appointments for analytics
public List<Appointment> getAppointments() {
    return appointments;
}
}