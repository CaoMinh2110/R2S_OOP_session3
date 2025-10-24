package session2;

import java.util.Scanner;

public class TrainingManagement {
    private final Scanner scanner = new Scanner(System.in);
    private final TraineeForm traineeForm = new TraineeForm(scanner);
    private final Trainee [] listOfTrainees = new Trainee[100];
    private byte count = 0;

    public TrainingManagement() {
    }

    public static void main(String[] args) throws IllegalAccessException {
        TrainingManagement tm = new TrainingManagement();
        String choice;
        String id, name, prompt;
        Trainee newTrainee, searchTrainee;

        while (true) {
            tm.menu();

            System.out.print("Enter your choice: ");
            choice = tm.scanner.nextLine().trim();

            if (tm.count == 0 && !choice.equals("1")) {
                System.out.println("\nYou need as least 1 trainee to use this function!");
                continue;
            }

            switch (choice) {
                case "1" -> tm.addTrainee();

                case "2" -> tm.displayAllTrainees();

                case "3" -> {
                    System.out.println("\nEnter trainee ID: ");
                    id = tm.traineeForm.getId();

                    searchTrainee = tm.findTraineeById(id);

                    prompt = searchTrainee != null ? searchTrainee.toString() : "\nTrainee not found!";
                    System.out.println(prompt);
                }

                case "4" -> {
                    name = tm.traineeForm.input("\nEnter trainee name: ", s -> s);
                    searchTrainee = tm.findTraineeByName(name);

                    prompt = searchTrainee != null ? searchTrainee.toString() : "\nTrainee not found!";
                    System.out.println(prompt);
                }

                case "5" -> {
                    System.out.println("\nEnter trainee ID: ");
                    id = tm.traineeForm.getId();

                    System.out.println("\nEnter trainee \"" + id + "\" information: ");
                    newTrainee = tm.traineeForm.getTrainee();

                    tm.updateTrainee(id, newTrainee);
                }

                case "6" -> {
                    return;
                }
            }
        }
    }

    private void addTrainee (){
        String id = traineeForm.getId();

        for (int i = 0; i < count; i++)
            if(listOfTrainees[i].getId().equals(id))  {
                System.out.println("\nTrainee ID duplicate!");
                return;
            }

        Trainee newTrainee = traineeForm.getTrainee();

        if(newTrainee == null) return;

        newTrainee.setId(id);
        listOfTrainees[count] = newTrainee;
        count++;
    }

    private void displayAllTrainees () throws IllegalAccessException {
        for (int i = 0; i < count; i++) {
            System.out.println(listOfTrainees[i].toString());
        }
    }

    private Trainee findTraineeById (String id){
        for (int i = 0; i < count; i++)
            if(listOfTrainees[i].getId().equals(id))  {
                System.out.println("\nTrainee with id \"" + id + "\"!");
                return listOfTrainees[i];
            }

        return null;
    }

    private Trainee findTraineeByName (String name){
        for (int i = 0; i < count; i++)
            if(listOfTrainees[i].getName().contains(name))  {
                System.out.println("\nTrainee with name \"" + name + "\"!");
                return listOfTrainees[i];
            }

        return null;
    }

    private void updateTrainee (String id, Trainee newTrainee){
        for (int i = 0; i < count; i++)
            if(listOfTrainees[i].getId().equals(id))  {
                listOfTrainees[i] = newTrainee;
                return;
            }

        System.out.println("\nTrainee not found!");
    }

    private void menu () {
        System.out.println("\n1. Create a trainee");
        System.out.println("2. Display all trainee");
        System.out.println("3. Find a trainee by ID");
        System.out.println("4. Find a trainee by name");
        System.out.println("5. Update a trainee by ID");
        System.out.println("6. Quit");
    }
}
