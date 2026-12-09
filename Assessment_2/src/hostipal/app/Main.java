package hostipal.app;

import hostipal.model.appointment;
import hostipal.service.DoctorPatientService;
import hostipal.service.AppointmentService;
import hostipal.service.analyticsService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Create service objects
        DoctorPatientService doctorService =
                new DoctorPatientService();

        AppointmentService appointmentService =
                new AppointmentService(doctorService);

        analyticsService analyticsService =
                new analyticsService(appointmentService);


        boolean running = true;

        // Application menu
        while (running) {

            System.out.println("""
                    
                    =====================================
                    HOSPITAL APPOINTMENT MANAGEMENT
                    =====================================
                    
                    1. Display All Doctors
                    2. Search Doctor By Specialization
                    3. Search Patient By ID
                    4. Book Appointment
                    5. Display All Appointments
                    6. Search Appointment By ID
                    7. Cancel Appointment
                    8. Display Today's Appointments
                    9. Generate Hospital Report
                    10. Generate Async Report
                    11. Exit
                    
                    =====================================
                    """);

            int choice = readInt("Enter Your Choice: ");

            try {

                switch (choice) {

                    // 1. Display all doctors
                    case 1 -> doctorService.displayAllDoctors();


                    // 2. Search doctor by specialization
                    case 2 -> {

                        String specialization =
                                readNonBlank("Enter Specialization: ");

                        var doctors =
                                doctorService.searchBySpecialization(
                                        specialization
                                );

                        if (doctors.isEmpty()) {

                            System.out.println("No doctors found.");

                        } else {

                            doctors.forEach(System.out::println);
                        }
                    }


                    // 3. Search patient by ID
                    case 3 -> {

                        int patientId =
                                readInt("Enter Patient ID: ");

                        doctorService.findPatientById(patientId)
                                .ifPresentOrElse(

                                    System.out::println,

                                    () -> System.out.println(
                                            "Patient not found."
                                    )
                                );
                    }


                    // 4. Book appointment
                    case 4 -> {

                        System.out.println(
                                "\n========== BOOK APPOINTMENT =========="
                        );

                        int patientId =
                                readInt("Enter Patient ID: ");

                        int doctorId =
                                readInt("Enter Doctor ID: ");

                        LocalDate date =
                                readDate("Enter Date (yyyy-MM-dd): ");

                        LocalTime time =
                                readTime("Enter Time (HH:mm): ");


                        appointmentService.bookAppointment(

                                patientId,
                                doctorId,
                                date,
                                time

                        ).ifPresentOrElse(

                                appointment -> {

                                    System.out.println(
                                            "\n========== CONFIRMATION =========="
                                    );

                                    appointmentService.printAppointment(
                                            appointment
                                    );

                                    System.out.println(
                                            "Appointment booked successfully!"
                                    );
                                },

                                () -> System.out.println(
                                        "Invalid Patient ID or Doctor ID."
                                )
                        );
                    }


                    // 5. Display all appointments
                    case 5 -> {

                        System.out.println("\nALL APPOINTMENTS:");

                        appointmentService.displayAppointments(
                                appointmentService.getAllAppointments()
                        );
                    }


                    // 6. Search appointment by ID
                    case 6 -> {

                        int appointmentId =
                                readInt("Enter Appointment ID: ");

                        appointmentService.findById(appointmentId)
                                .ifPresentOrElse(

                                    appointmentService::printAppointment,

                                    () -> System.out.println(
                                            "Appointment not found."
                                    )
                                );
                    }


                    // 7. Cancel appointment
                    case 7 -> {

                        int appointmentId =
                                readInt("Enter Appointment ID: ");

                        boolean cancelled =
                                appointmentService.cancelAppointment(
                                        appointmentId
                                );

                        if (cancelled) {

                            System.out.println(
                                    "Appointment cancelled successfully."
                            );

                        } else {

                            System.out.println(
                                    "Appointment not found or already cancelled."
                            );
                        }
                    }


                    // 8. Display today's appointments
                    case 8 -> {

                        System.out.println(
                                "\nTODAY'S APPOINTMENTS:"
                        );

                        appointmentService.displayAppointments(
                                appointmentService.getTodaysAppointments()
                        );
                    }


                    // 9. Generate hospital report
                    case 9 -> analyticsService.printHospitalReport();


                    // 10. Generate asynchronous report
                    case 10 -> analyticsService.generateAsyncReport();


                    // 11. Exit
                    case 11 -> {

                        running = false;

                        System.out.println(
                                "Thank you for using Hospital Management System!"
                        );
                    }


                    // Invalid menu choice
                    default -> System.out.println(
                            "Invalid choice. Please select 1-11."
                    );
                }

            } catch (IllegalStateException e) {

                System.out.println(
                        "Booking Error: " + e.getMessage()
                );

            } catch (Exception e) {

                System.out.println(
                        "An error occurred: " + e.getMessage()
                );
            }
        }

        sc.close();
    }


    // Read integer input safely
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().strip();

            try {

                if (input.isBlank()) {
                    throw new NumberFormatException();
                }

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }


    // Read non-empty String
    private static String readNonBlank(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().strip();

            if (!input.isBlank()) {
                return input;
            }

            System.out.println("Input cannot be empty.");
        }
    }


    // Read date
    private static LocalDate readDate(String message) {

        while (true) {

            System.out.print(message);

            try {

                return LocalDate.parse(
                        sc.nextLine().strip()
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date. Example: 2026-12-10"
                );
            }
        }
    }


    // Read time
    private static LocalTime readTime(String message) {

        while (true) {

            System.out.print(message);

            try {

                return LocalTime.parse(
                        sc.nextLine().strip()
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid time. Example: 10:30"
                );
            }
        }
    }
}
