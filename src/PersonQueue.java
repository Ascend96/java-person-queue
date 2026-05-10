import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class PersonQueue {
    // queue
    private final Queue<Person> queue;

    // constructor
    public PersonQueue() {
        queue = new LinkedList<>();
    }

    // add person to queue
    public void addPerson(Person person) {
        queue.add(person);
    }

    // display unsorted queue
    public void displayQueue() {
        System.out.println("\nOriginal Queue:");

        for (Person person : queue) {
            System.out.println(person);
        }
    }

    // display list sorted by last name
    public void displaySortedByLastName() {
        List<Person> sortedList = createListFromQueue();

        quickSortByLastName(sortedList, 0, sortedList.size() - 1);

        System.out.println("\nSorted by Last Name (Descending):");

        displayList(sortedList);
    }

    // display list sorted by age
    public void displaySortedByAge() {
        List<Person> sortedList = createListFromQueue();

        quickSortByAge(sortedList, 0, sortedList.size() - 1);

        System.out.println("\nSorted by Age (Descending):");

        displayList(sortedList);
    }

    // convert queue to list
    private List<Person> createListFromQueue() {
        return new ArrayList<>(queue);
    }

    // display list
    private void displayList(List<Person> list) {
        for (Person person : list) {
            System.out.println(person);
        }
    }


    // quick sort by last name methods
    private void quickSortByLastName(List<Person> list, int low, int high) {
        if (low < high) {

            int pivotIndex = partitionByLastName(list, low, high);

            quickSortByLastName(list, low, pivotIndex - 1);

            quickSortByLastName(list, pivotIndex + 1, high);
        }
    }

    private int partitionByLastName(List<Person> list, int low, int high) {
        String pivot = list.get(high).getLastName();

        int smallerIndex = low - 1;

        for (int currentIndex = low; currentIndex < high; currentIndex++) {

            if (isLastNameGreater(
                    list.get(currentIndex).getLastName(),
                    pivot)) {

                smallerIndex++;

                swap(list, smallerIndex, currentIndex);
            }
        }

        swap(list, smallerIndex + 1, high);

        return smallerIndex + 1;
    }

    private boolean isLastNameGreater(String current, String pivot) {
        return current.compareToIgnoreCase(pivot) > 0;
    }

    // quick sort by age methods
    private void quickSortByAge(List<Person> list, int low, int high) {
        if (low < high) {

            int pivotIndex = partitionByAge(list, low, high);

            quickSortByAge(list, low, pivotIndex - 1);

            quickSortByAge(list, pivotIndex + 1, high);
        }
    }

    private int partitionByAge(List<Person> list, int low, int high) {
        int pivot = list.get(high).getAge();

        int smallerIndex = low - 1;

        for (int currentIndex = low; currentIndex < high; currentIndex++) {

            if (isAgeGreater(
                    list.get(currentIndex).getAge(),
                    pivot)) {

                smallerIndex++;

                swap(list, smallerIndex, currentIndex);
            }
        }

        swap(list, smallerIndex + 1, high);

        return smallerIndex + 1;
    }

    private boolean isAgeGreater(int currentAge, int pivotAge) {
        return currentAge > pivotAge;
    }


    // swapping logic
    private void swap(List<Person> list, int firstIndex, int secondIndex) {
        Person temporaryPerson = list.get(firstIndex);

        list.set(firstIndex, list.get(secondIndex));

        list.set(secondIndex, temporaryPerson);
    }
}