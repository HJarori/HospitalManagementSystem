package hostipal.data;

import hostipal.model.Doctor;
import hostipal.model.patient;

import java.util.List;
import java.util.Map;

public class hospitaldata {

    // Predefined Doctor Records
    public static final List<Doctor> DOCTORS = List.of(

        new hostipal.model.Doctor(101, "Dr. Amit", "Cardiologist", 800),

        new Doctor(102, "Dr. Priya", "Dermatologist", 600),

        new Doctor(103, "Dr. Rahul", "Neurologist", 1000),

        new Doctor(104, "Dr. Neha", "Dentist", 500),

        new Doctor(105, "Dr. Karan", "Orthopedic", 700)

    );

    // Predefined Patient Records
    public static final Map<Integer, patient> PATIENTS = Map.of(

        201, new patient(201, "Rahul"),

        202, new patient(202, "Sneha"),

        203, new patient(203, "Arjun"),

        204, new patient(204, "Priya"),

        205, new patient(205, "Aditi")

    );
}

