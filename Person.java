package l5week7workshop;


public class Person {
    int personID;
    String name;
    int age;
    String gender;
    String address;
    String contactDetails;

    /**
     * Displays personal details.
     */
    public void viewPersonalDetails() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

