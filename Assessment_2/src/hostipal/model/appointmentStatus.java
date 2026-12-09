package hostipal.model;

public sealed interface appointmentStatus
        permits booked, cancelled {
}

