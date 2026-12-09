package hospital.service;

import hospital.model.Doctor;
import hospital.util.DataStore;

import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class DoctorService {

    // 1. Display all doctors
    public void displayAllDoctors() {

        System.out.println("\n========== ALL DOCTORS ==========");

        Consumer<Doctor> displayDoctor = System.out::println;

        DataStore.DOCTORS.forEach(displayDoctor);
    }

    // 2. Search doctors by specialization
    public void searchBySpecialization(String specialization) {

        System.out.println("\n========== SEARCH DOCTOR ==========");

        DataStore.DOCTORS.stream()
                .filter(doctor ->
                        doctor.specialization().equalsIgnoreCase(specialization))
                .forEach(System.out::println);
    }

    // 3. Filter doctors with fee above 600
    public void doctorsWithFeeAbove600() {

        System.out.println("\n========== DOCTORS WITH FEE ABOVE ₹600 ==========");

        Predicate<Doctor> feePredicate =
                doctor -> doctor.fee() > 600;

        DataStore.DOCTORS.stream()
                .filter(feePredicate)
                .forEach(System.out::println);
    }

    // 4. Sort doctors by consultation fee
    public void sortByFee() {

        System.out.println("\n========== DOCTORS SORTED BY FEE ==========");

        DataStore.DOCTORS.stream()
                .sorted(Comparator.comparingDouble(Doctor::fee))
                .forEach(System.out::println);
    }

    // 5. Demonstrate Function
    public void displayDoctorNames() {

        System.out.println("\n========== DOCTOR NAMES ==========");

        Function<Doctor, String> getName =
                Doctor::name;

        DataStore.DOCTORS.stream()
                .map(getName)
                .forEach(System.out::println);
    }

    // 6. Demonstrate Supplier
    public void displayFirstDoctor() {

        System.out.println("\n========== FIRST DOCTOR ==========");

        Supplier<Doctor> firstDoctor =
                () -> DataStore.DOCTORS.get(0);

        System.out.println(firstDoctor.get());
    }
}