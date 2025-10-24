package session1;

import java.util.Map;

public class Student {
    String id;
    String name;
    byte age;
    String address;
    String gender;
    String email;

    boolean input (String id) {
        Map<Integer, String> genderMap = Map.of(
                1, "Male",
                2, "Female"
        );

        String name = InputHelper.inputString("Enter student name: ");
        byte age = InputHelper.inputByte("Enter student age: ");
        String address = InputHelper.inputString("Enter student address: ");
        String gender = genderMap.get(InputHelper.inputInt("Enter student gender (1 = Male, 2 = Female): "));
        String email = InputHelper.inputString("Enter student email: ");

        if(validName(name) && validAge(age) && validGender(gender)){
            this.id = id;
            this.name = name;
            this.age = age;
            this.address = address;
            this.gender = gender;
            this.email = email;
            return true;
        }
        else {
            System.out.println("\nInvalid student information!");
            return false;
        }
    }

    boolean validName (String name){
        return !name.isEmpty();
    }

    boolean validAge (byte age){
        return age >= 18;
    }

    boolean validGender (String gender){
        return gender != null && !gender.isEmpty();
    }
}
