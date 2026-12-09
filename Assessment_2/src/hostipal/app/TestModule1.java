
package hostipal.app;

import hostipal.service.DoctorPatientService;

public class TestModule1 {

    public static void main(String[] args) {

        DoctorPatientService service =
                new DoctorPatientService();

        // Display all doctors
        service.displayAllDoctors();

        // Search by specialization
        System.out.println("\nCardiologists:");

        service.searchBySpecialization("Cardiologist")
                .forEach(System.out::println);

        // Search patient
        System.out.println("\nSearch Patient:");

        service.findPatientById(201)
                .ifPresentOrElse(
                    System.out::println,
                    () -> System.out.println("Patient not found")
                );

        // Filter fees above 600
        System.out.println("\nDoctors with fee above 600:");

        service.displayDoctorsWithFeeAbove600();

        // Sort by fee
        System.out.println("\nDoctors sorted by fee:");

        service.displayDoctorsSortedByFee();
    }
}

