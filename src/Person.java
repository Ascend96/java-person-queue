public class Person {
    // variables
    private final String firstName;
    private final String lastName;
    private final int age;

    // constructor
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // getters (used for sorting by last name/age)
    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    // override to display info for person
    @Override
    public String toString() {
        return firstName + " " + lastName + " - Age: " + age;
    }
}