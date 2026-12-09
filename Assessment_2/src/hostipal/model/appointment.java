package hostipal.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record appointment(

        int id,

        patient patient,

        Doctor doctor,

        LocalDate date,

        LocalTime time,

        double fee,

        appointmentStatus status

) {

    // Convert appointment status into readable text
    public String statusText() {

        return switch (status) {

            case booked ignored -> "BOOKED";

            case cancelled ignored -> "CANCELLED";

        };
    }

    // Return a new appointment with cancelled status
    public appointment cancel() {

        return new appointment(
                id,
                patient,
                doctor,
                date,
                time,
                fee,
                new cancelled()
        );
    }
}
