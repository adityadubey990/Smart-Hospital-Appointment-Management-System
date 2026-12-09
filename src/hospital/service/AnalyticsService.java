package hospital.service;

import hospital.model.Appointment;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AnalyticsService {

    private final List<Appointment> appointments;

    public AnalyticsService(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    // Generate hospital analytics report
    public void generateHospitalReport() {

        System.out.println();
        System.out.println("========== HOSPITAL REPORT ==========");

        long totalAppointments = appointments.size();

        long bookedAppointments = appointments.stream()
                .filter(appointment ->
                        appointment.status().equals("BOOKED"))
                .count();

        long cancelledAppointments = appointments.stream()
                .filter(appointment ->
                        appointment.status().equals("CANCELLED"))
                .count();

        double totalRevenue = appointments.stream()
                .filter(appointment ->
                        appointment.status().equals("BOOKED"))
                .mapToDouble(Appointment::fee)
                .sum();

        Map<String, Long> doctorWiseAppointments =
                appointments.stream()
                        .collect(Collectors.groupingBy(
                                appointment -> appointment.doctor().name(),
                                Collectors.counting()
                        ));

        String highestBookedDoctor =
                doctorWiseAppointments.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("No appointments");

        System.out.println();
        System.out.println("Total Appointments  : " + totalAppointments);
        System.out.println("Booked Appointments : " + bookedAppointments);
        System.out.println("Cancelled           : " + cancelledAppointments);
        System.out.println();
        System.out.println("Total Revenue       : Rs." + totalRevenue);
        System.out.println();
        System.out.println("Doctor With Highest Appointments : "
                + highestBookedDoctor);

        System.out.println();
        System.out.println("Doctor Wise Appointments:");

        doctorWiseAppointments.forEach(
                (doctor, count) ->
                        System.out.println(doctor + " : " + count)
        );

        System.out.println();
        System.out.println("Report Generated Successfully!");
    }
}