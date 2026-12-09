
package hostipal.app;

import hostipal.service.DoctorPatientService;
import hostipal.service.AppointmentService;

import java.time.LocalDate;
import java.time.LocalTime;

public class TestModule2 {

    public static void main(String[] args) {

        DoctorPatientService doctorService =
                new DoctorPatientService();

        AppointmentService appointmentService =
                new AppointmentService(doctorService);


        // Book first appointment
        var appointment =
                appointmentService.bookAppointment(

                        201,

                        101,

                        LocalDate.now(),

                        LocalTime.of(10, 30)
                );


        appointment.ifPresent(
                appointmentService::printAppointment
        );


        // Display all appointments
        System.out.println("\nALL APPOINTMENTS:");

        appointmentService.displayAppointments(
                appointmentService.getAllAppointments()
        );


        // Search appointment
        System.out.println("\nSEARCH APPOINTMENT:");

        appointmentService.findById(5001)
                .ifPresentOrElse(

                        appointmentService::printAppointment,

                        () -> System.out.println("Not found")
                );


        // Try duplicate booking
        System.out.println("\nTEST DUPLICATE BOOKING:");

        try {

            appointmentService.bookAppointment(

                    202,

                    101,

                    LocalDate.now(),

                    LocalTime.of(10, 30)
            );

        } catch (IllegalStateException e) {

            System.out.println(e.getMessage());
        }


        // Cancel appointment
        System.out.println("\nCANCELLING APPOINTMENT:");

        boolean cancelled =
                appointmentService.cancelAppointment(5001);

        System.out.println("Cancelled: " + cancelled);


        // Display after cancellation
        appointmentService.findById(5001)
                .ifPresent(
                        appointmentService::printAppointment
                );

    }
}
