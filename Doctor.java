package l5week7workshop;


public class Doctor extends Person {
    int doctorID;
    String department;

    /**
     * Views patient details.
     */
    public void seePatientDetails() {
        System.out.println("Viewing patient details.");
    }

    /**
     * Prescribes treatment.
     */
    public void prescribeTreatment() {
        System.out.println("Treatment prescribed.");
    }
}

