package l5week7workshop;


public class Appointment {
    int appointmentID;
    String appointmentDate;
    String appointmentTime;

    public void rescheduleAppointment() {
        System.out.println("Appointment rescheduled.");
    }

    public void cancelAppointment() {
        System.out.println("Appointment cancelled.");
    }

    public void viewAppointmentDetails() {
        System.out.println("Viewing appointment details.");
    }
}

