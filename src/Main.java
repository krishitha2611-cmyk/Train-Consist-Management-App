import java.util.*;
import java.util.stream.Collectors;

// Bogie class
class Bogie {
    String name;
    String type;

    public Bogie(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public String toString() {
        return name;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Create list of bogies
        List<Bogie> bogies = Arrays.asList(
                new Bogie("B1", "Sleeper"),
                new Bogie("B2", "AC Chair"),
                new Bogie("B3", "Sleeper"),
                new Bogie("B4", "First Class"),
                new Bogie("B5", "AC Chair")
        );

        // Grouping by type
        Map<String, List<Bogie>> groupedBogies =
                bogies.stream()
                        .collect(Collectors.groupingBy(Bogie::getType));

        // Print result
        for (String type : groupedBogies.keySet()) {
            System.out.println(type + " -> " + groupedBogies.get(type));
        }
    }
}