package session3;

import java.util.Scanner;
import java.util.function.Function;

public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static <T> T input(String prompt, Function<String, T> parser) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine();
                return parser.apply(line);
            } catch (Exception e) {
                System.out.println("Invalid input, please enter again!");
            }
        }
    }
    public static int inputInt(String prompt) {
        return input(prompt, Integer::parseInt);
    }

    public static String inputString(String prompt) {
        return input(prompt, s -> s);
    }

    public static Boolean inputBoolean(String prompt) {
        return input(prompt, Boolean::parseBoolean);
    }
}
