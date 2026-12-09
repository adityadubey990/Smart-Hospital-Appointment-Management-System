package hospital.service;

import hospital.model.Patient;
import hospital.util.DataStore;

import java.util.Optional;

public class PatientService {

    public void searchPatientById(int patientId) {

        System.out.println("\n========== SEARCH PATIENT ==========");

        Optional<Patient> patient = Optional.ofNullable(
                DataStore.PATIENTS.get(patientId)
        );

        patient.ifPresentOrElse(
                System.out::println,
                () -> System.out.println(
                        "Patient not found with ID: " + patientId
                )
        );
    }
}