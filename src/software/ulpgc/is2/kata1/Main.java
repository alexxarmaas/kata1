package software.ulpgc.is2.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Alejandro", LocalDate.of(2002,9,19));
        System.out.println(person);
    }
}
