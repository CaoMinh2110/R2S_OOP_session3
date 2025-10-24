package session1;

import java.lang.reflect.Field;

public class StudentManagement{
    byte studentCount = 0;
    Student[] students = new Student[100];

    private void menu () {
        System.out.println("\n1. Create a student");
        System.out.println("2. Display all");
        System.out.println("3. Find a student by ID");
        System.out.println("4. Update a student by ID");
        System.out.println("5. Quit");
    }

    private void printLine (Object content) throws IllegalAccessException {
        Field[] fields = Student.class.getDeclaredFields();
        String space = "%-20s";

        for(Field field : fields){
            System.out.print(String.format(space, "+").replace(' ', '-'));
        }
        System.out.println("+");

        if(content == null) return;

        for(Field field : fields) {
            if (content instanceof Student)
                System.out.printf(space, "|" + field.get(content));
            else
                System.out.printf(space, "|" + field.getName().toUpperCase());
        }
        System.out.println("|");
    }

    private void updateStudent() throws IllegalAccessException {
        String id  = InputHelper.inputString("\nEnter student id: ");

        for (int i = 0; i < studentCount; i++)
            if(students[i].id.equals(id))  {
                System.out.println("\nEnter student \"" + id + "\" information: ");
                students[i].input(id);
                return;
            }

        System.out.println("\nStudent not found!");
    }

    private void findById() throws IllegalAccessException {
        String id = InputHelper.inputString("\nEnter student id: ");

        for (int i = 0; i < studentCount; i++)
            if(students[i].id.equals(id))  {
                System.out.println("\nStudent with ID " + id + ": ");
                printLine(Student.class.getDeclaredFields());
                printLine(students[i]);
                printLine(null);
                return;
            }

        System.out.println("\nStudent not found!");
    }

    private void showAllStudent() throws IllegalAccessException {
        printLine(Student.class.getDeclaredFields());

        for (int i = 0; i < studentCount; i++) {
            printLine(students[i]);
        }

        printLine(null);
    }

    private void addStudent (){
        Student student = new Student();

        String id = InputHelper.inputString("\nEnter student id: ");

        for(int i = 0; i < studentCount; i++)
            if(students[i].id.equals(id)) {
                System.out.println("ID duplicate!");
                return;
            }

        if(student.input(id)) {
            students[studentCount] = student;
            studentCount++;
        }
    }

    public static void main(String[] args) throws IllegalAccessException {
        StudentManagement sm = new StudentManagement();
        byte choice;

        while (true) {
            sm.menu();

            choice = InputHelper.inputByte("Enter your choice: ");

            if(sm.studentCount == 0 && choice > 1){
                System.out.println("\nYou need as least 1 student to use this function!");
                continue;
            }

            switch (choice) {
                case 1:
                    sm.addStudent();
                    break;

                case 2:
                    sm.showAllStudent();
                    break;

                case 3:
                    sm.findById();
                    break;

                case 4:
                    sm.updateStudent();
                    break;

                case 5:
                    return;
            }
        }
    }
}