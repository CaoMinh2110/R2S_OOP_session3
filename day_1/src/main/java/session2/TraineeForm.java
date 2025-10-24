package session2;

import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

public class TraineeForm {
    private final Scanner scanner;

    public TraineeForm(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getId(){
        while(true) {
            String id = input("\nEnter trainee ID: ", s -> s);
            if (!id.isEmpty())
                return id;
            else
                System.out.println("\nMust enter trainee ID!");
        }
    }

    public Trainee getTrainee () {
        Map<Integer, String> genderMap = Map.of(
                1, "Male",
                2, "Female"
        );

        String name = input("Enter trainee name: ", s -> s);
        String gender = genderMap.get(input("Enter trainee gender (1 = Male, 2 = Gender): ", Integer::parseInt));
        byte age = input("Enter trainee age: ", Byte::parseByte);

        if (name.isEmpty()) {
            System.out.println("Must enter trainee name!");
            return null;
        }
        if (age < 6) {
            System.out.println("Trainee age not allow!");
            return null;
        }
        if (gender == null || gender.isEmpty()) {
            System.out.println("Trainee gender must be male or female!");
            return null;
        }

        return new Trainee("", name, gender, age);
    }

    public <T> T input(String prompt, Function<String, T> parser) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine().trim();
                return parser.apply(line);
            } catch (Exception e) {
                System.out.println("Invalid input, please enter again!");
            }
        }
    }
}
