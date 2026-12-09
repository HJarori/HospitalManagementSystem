package hostipal.service;

import hostipal.model.appointment;
import hostipal.model.booked;

import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class analyticsService {

    private final AppointmentService appointmentService;


    // Constructor
    public analyticsService(
            AppointmentService appointmentService) {

        this.appointmentService = appointmentService;
    }


    // Get all appointments
    private List<appointment> appointments() {

        return appointmentService.getAllAppointments();
    }


    // 1. Count total appointments
    public long totalAppointments() {

        return appointments().size();
    }


    // 2. Count booked appointments
    public long bookedAppointments() {

        return appointments().stream()

                .filter(a -> a.status() instanceof booked)

                .count();
    }


    // 3. Count cancelled appointments
    public long cancelledAppointments() {

        return totalAppointments() - bookedAppointments();
    }


    // 4. Calculate total revenue
    public double totalRevenue() {

        return appointments().stream()

                .filter(a -> a.status() instanceof booked)

                .mapToDouble(appointment::fee)

                .sum();
    }


    // 5. Group appointments by doctor
    public Map<String, Long> appointmentsByDoctor() {

        return appointments().stream()

                .collect(
                    Collectors.groupingBy(

                        a -> a.doctor().name(),

                        Collectors.counting()
                    )
                );
    }


    // 6. Doctor with highest appointments
    public String doctorWithHighestAppointments() {

        return appointmentsByDoctor().entrySet().stream()

                .max(Map.Entry.comparingByValue())

                .map(e -> e.getKey() +
                        " (" + e.getValue() + " appointments)")

                .orElse("No appointments available");
    }


    // 7. Generate normal hospital report
    public void printHospitalReport() {

        var grouped = appointmentsByDoctor();

        StringBuilder doctorLines = new StringBuilder();

        grouped.forEach((doctor, count) ->

                doctorLines.append(
                    String.format(
                        "%-20s : %d%n",
                        doctor,
                        count
                    )
                )
        );

        if (grouped.isEmpty()) {

            doctorLines.append("No appointments available.\n");
        }


        String report = """

                ========== HOSPITAL REPORT ==========

                Total Appointments     : %d

                Booked Appointments    : %d

                Cancelled Appointments: %d

                Total Revenue          : Rs.%.2f


                Doctor Wise Appointments:

                %s

                Doctor with Most Appointments: %s

                =====================================

                """.formatted(

                totalAppointments(),

                bookedAppointments(),

                cancelledAppointments(),

                totalRevenue(),

                doctorLines,

                doctorWithHighestAppointments()
        );

        System.out.println(report);
    }


    // 8. Generate asynchronous report
    public void generateAsyncReport() {

        // Create a thread pool with two threads
        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        try {

            // Task 1: Calculate appointment statistics
            Callable<String> statisticsTask = () -> {

                return "Total: " + totalAppointments()

                        + ", Booked: " + bookedAppointments()

                        + ", Cancelled: " + cancelledAppointments()

                        + ", Busiest doctor: "
                        + doctorWithHighestAppointments();
            };


            // Task 2: Calculate total revenue
            Callable<Double> revenueTask =
                    this::totalRevenue;


            // Submit both tasks
            Future<String> statisticsFuture =
                    executor.submit(statisticsTask);

            Future<Double> revenueFuture =
                    executor.submit(revenueTask);


            // Get results
            System.out.println(
                    "\n========== ASYNC HOSPITAL REPORT =========="
            );

            System.out.println(
                    "Appointment Statistics: "
                    + statisticsFuture.get()
            );

            System.out.printf(
                    "Total Revenue: Rs.%.2f%n",
                    revenueFuture.get()
            );

            System.out.println(
                    "Async Report Generated Successfully!"
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Report generation interrupted.");

        } catch (java.util.concurrent.ExecutionException e) {

            System.out.println(
                    "Report generation failed: " + e.getMessage()
            );

        } finally {

            executor.shutdown();
        }


        // CompletableFuture implementation
        CompletableFuture

                .supplyAsync(this::totalRevenue)

                .thenApply(revenue ->

                        "Revenue calculated asynchronously: Rs."
                        + String.format("%.2f", revenue)
                )

                .thenAccept(System.out::println)

                .join();
    }
}

