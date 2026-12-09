
package hostipal.app;

import hostipal.service.DoctorPatientService;
import hostipal.service.AppointmentService;
import hostipal.service.analyticsService;

import java.time.LocalDate;
import java.time.LocalTime;

public class TestModule3 {

    public static void main(String[] args) {

        DoctorPatientService doctorService =
                new DoctorPatientService();

        AppointmentService appointmentService =
                new AppointmentService(doctorService);

        analyticsService analyticsService =
                new analyticsService(appointmentService);


        // Book appointment 1
        appointmentService.bookAppointment(
                201, 101,
                LocalDate.now(),
                LocalTime.of(10, 30)
        );


        // Book appointment 2
        appointmentService.bookAppointment(
                202, 102,
                LocalDate.now(),
                LocalTime.of(11, 30)
        );


        // Book appointment 3
        appointmentService.bookAppointment(
                203, 101,
                LocalDate.now(),
                LocalTime.of(12, 30)
        );


        // Book appointment 4
        appointmentService.bookAppointment(
                204, 103,
                LocalDate.now(),
                LocalTime.of(13, 30)
        );


        // Cancel appointment 5002
        appointmentService.cancelAppointment(5002);


        // Generate normal report
        System.out.println("\nNORMAL REPORT");

        analyticsService.printHospitalReport();


        // Generate asynchronous report
        System.out.println("\nASYNC REPORT");

        analyticsService.generateAsyncReport();

    }
}

