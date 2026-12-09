package hospital.util;

import hospital.model.Doctor;
import hospital.model.Patient;

import java.util.List;
import java.util.Map;

public class DataStore {

    public static final List<Doctor> DOCTORS = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    public static final Map<Integer, Patient> PATIENTS = Map.of(
            201, new Patient(201, "Rahul", "9876543210"),
            202, new Patient(202, "Anjali", "9876543211"),
            203, new Patient(203, "Rohan", "9876543212"),
            204, new Patient(204, "Priya", "9876543213"),
            205, new Patient(205, "Aman", "9876543214")
    );
}