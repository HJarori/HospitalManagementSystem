package hostipal.service;



import hostipal.model.appointment;
import hostipal.model.booked;
import hostipal.model.cancelled;
import hostipal.model.Doctor;
import hostipal.model.patient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AppointmentService {

    private final DoctorPatientService doctorPatientService;

    // Stores all appointments
    private final List<appointment> appointments =
            new ArrayList<>();

    // Starting appointment ID
    private int nextAppointmentId = 5001;


    // Constructor
    public AppointmentService(
            DoctorPatientService doctorPatientService) {

        this.doctorPatientService = doctorPatientService;
    }


    // 1. Book Appointment
    public Optional<appointment> bookAppointment(

            int patientId,
            int doctorId,
            LocalDate date,
            LocalTime time) {


        // Find patient using Patient ID
        Optional<patient> patientOptional =
                doctorPatientService.findPatientById(patientId);


        // Find doctor using Doctor ID
        Optional<Doctor> doctorOptional =
                doctorPatientService.findDoctorById(doctorId);


        // Check whether patient and doctor exist
        if (patientOptional.isEmpty() ||
                doctorOptional.isEmpty()) {

            return Optional.empty();
        }


        patient patient = patientOptional.get();

        Doctor doctor = doctorOptional.get();


        // 2. Prevent duplicate bookings
        boolean slotAlreadyBooked = appointments.stream()

                .filter(a -> a.doctor().id() == doctorId)

                .filter(a -> a.date().equals(date))

                .filter(a -> a.time().equals(time))

                .anyMatch(a -> a.status() instanceof booked);


        if (slotAlreadyBooked) {

            throw new IllegalStateException(
                    "This doctor already has an appointment at that time."
            );
        }


        // 3. Automatically calculate consultation fee
        double fee = doctor.fee();


        // 4. Create new appointment
        appointment appointment = new appointment(

                nextAppointmentId++,

                patient,

                doctor,

                date,

                time,

                fee,

                new booked()
        );


        // 5. Store appointment
        appointments.add(appointment);


        return Optional.of(appointment);
    }


    // 6. Search appointment by ID
    public Optional<appointment> findById(
            int appointmentId) {

        return appointments.stream()

                .filter(a -> a.id() == appointmentId)

                .findFirst();
    }


    // 7. Display all appointments
    public List<appointment> getAllAppointments() {

        return List.copyOf(appointments);
    }


    // 8. Cancel appointment
    public boolean cancelAppointment(int appointmentId) {

        Optional<appointment> found =
                findById(appointmentId);


        if (found.isEmpty() ||
                found.get().status() instanceof cancelled) {

            return false;
        }


        appointment oldAppointment = found.get();


        // Replace old appointment with cancelled version
        appointments.set(

                appointments.indexOf(oldAppointment),

                oldAppointment.cancel()
        );


        return true;
    }


    // 9. Display today's appointments
    public List<appointment> getTodaysAppointments() {

        LocalDate today = LocalDate.now();

        return appointments.stream()

                .filter(a -> a.date().equals(today))

                .toList();
    }


    // Display appointment list
    public void displayAppointments(
            List<appointment> list) {

        if (list.isEmpty()) {

            System.out.println("No appointments found.");

            return;
        }

        list.forEach(this::printAppointment);
    }


    // Print appointment details
    public void printAppointment(appointment a) {

        var dateFormat =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        var timeFormat =
                DateTimeFormatter.ofPattern("hh:mm a");


        System.out.printf("""

                ---------------------------------------------
                Appointment ID : %d
                Patient         : %s (ID: %d)
                Doctor          : %s (ID: %d)
                Date            : %s
                Time            : %s
                Consultation Fee: Rs.%.2f
                Status          : %s
                ---------------------------------------------

                """,

                a.id(),

                a.patient().name(),
                a.patient().id(),

                a.doctor().name(),
                a.doctor().id(),

                a.date().format(dateFormat),

                a.time().format(timeFormat),

                a.fee(),

                a.statusText()
        );
    }
}

