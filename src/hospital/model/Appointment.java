package hospital.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(
        int appointmentId,
        Patient patient,
        Doctor doctor,
        LocalDate date,
        LocalTime time,
        double fee,
        String status
) {
}