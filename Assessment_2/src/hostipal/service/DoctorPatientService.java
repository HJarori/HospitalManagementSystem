
package hostipal.service;

import hostipal.data.hospitaldata;
import hostipal.model.Doctor;
import hostipal.model.patient;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class DoctorPatientService {

    // Access predefined data
    private final List<Doctor> doctors = hospitaldata.DOCTORS;

    private final Map<Integer, patient> patients = hospitaldata.PATIENTS;


    // 1. Display all doctors
    public void displayAllDoctors() {

        System.out.println("\n========== DOCTOR LIST ==========");

        Consumer<Doctor> printer = System.out::println;

        doctors.forEach(printer);
    }


    // 2. Search doctor by specialization
    public List<Doctor> searchBySpecialization(String specialization) {

        Predicate<Doctor> matches = doctor ->
                doctor.specialization()
                .equalsIgnoreCase(specialization.strip());

        return doctors.stream()
                .filter(matches)
                .toList();
    }


    // 3. Search patient by ID
    public Optional<patient> findPatientById(int patientId) {

        return Optional.ofNullable(
                patients.get(patientId)
        );
    }


    // Find doctor by ID
    public Optional<Doctor> findDoctorById(int doctorId) {

        return doctors.stream()
                .filter(doctor -> doctor.id() == doctorId)
                .findFirst();
    }


    // 4. Filter doctors having fees above Rs.600
    public List<Doctor> doctorsWithFeeAbove600() {

        Predicate<Doctor> feeAbove600 =
                doctor -> doctor.fee() > 600;

        return doctors.stream()
                .filter(feeAbove600)
                .toList();
    }


    // 5. Sort doctors by consultation fee
    public List<Doctor> sortDoctorsByFee() {

        return doctors.stream()
                .sorted(
                    Comparator.comparingDouble(Doctor::fee)
                )
                .toList();
    }


    // Display doctors with fees above Rs.600
    public void displayDoctorsWithFeeAbove600() {

        doctorsWithFeeAbove600()
                .forEach(System.out::println);
    }


    // Display doctors sorted by fees
    public void displayDoctorsSortedByFee() {

        sortDoctorsByFee()
                .forEach(System.out::println);
    }


    // Supplier example
    public Supplier<List<Doctor>> doctorSupplier() {

        return () -> doctors;
    }


    // Function example
    public Function<Doctor, String> doctorSummary() {

        return doctor ->
                doctor.name() + " - "
                + doctor.specialization()
                + " - Rs." + doctor.fee();
    }
}

