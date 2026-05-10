import java.util.Scanner;

public class Main {
    // constant to control number of people being created
    private static final int NUMBER_OF_PEOPLE = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PersonQueue personQueue = new PersonQueue();

        displayProgramTitle();

        collectPeople(scanner, personQueue);

        displayResults(personQueue);

        scanner.close();
    }

    // display program title
    private static void displayProgramTitle() {
        System.out.println("=================================");
        System.out.println("      PERSON QUEUE PROGRAM      ");
        System.out.println("=================================");
    }

    // gather user input
    private static void collectPeople(
            Scanner scanner,
            PersonQueue personQueue) {
        System.out.println("\nEnter information for "
                + NUMBER_OF_PEOPLE + " people.");

        for (int personNumber = 1;
             personNumber <= NUMBER_OF_PEOPLE;
             personNumber++) {

            Person person = createPerson(scanner, personNumber);

            personQueue.addPerson(person);
        }
    }

    // create person
    private static Person createPerson(
            Scanner scanner,
            int personNumber) {
        System.out.println("\nPerson " + personNumber);

        String firstName = getFirstName(scanner);

        String lastName = getLastName(scanner);

        int age = getAge(scanner);

        return new Person(firstName, lastName, age);
    }

    // get first name
    private static String getFirstName(Scanner scanner) {
        System.out.print("Enter First Name: ");

        return scanner.nextLine();
    }

    // get last name
    private static String getLastName(Scanner scanner) {
        System.out.print("Enter Last Name: ");

        return scanner.nextLine();
    }

    // get age
    private static int getAge(Scanner scanner) {
        System.out.print("Enter Age: ");

        return Integer.parseInt(scanner.nextLine());
    }


    // display results
    private static void displayResults(PersonQueue personQueue) {
        personQueue.displayQueue();

        personQueue.displaySortedByLastName();

        personQueue.displaySortedByAge();
    }
}