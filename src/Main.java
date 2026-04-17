import java.util.*;

// Bogie class
class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Create list of bogies with seat capacity
        List<Bogie> bogies = Arrays.asList(
                new Bogie("B1", 72),
                new Bogie("B2", 50),
                new Bogie("B3", 72),
                new Bogie("B4", 30)
        );

        // Calculate total seats using map + reduce
        int totalSeats = bogies.stream()
                .map(b -> b.getCapacity())   // extract capacity
                .reduce(0, Integer::sum);   // sum all values

        // Print result
        System.out.println("Total Seating Capacity: " + totalSeats);
    }
}