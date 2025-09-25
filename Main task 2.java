Main task 2.java
import java.util.Scanner; // 2.c

public class Main {
    public static void main(String[] args) {
        // spørg om navn
        System.out.println("Please type your name");

        // lav Scanner object
        Scanner scanner = new Scanner(System.in);

        // læs navn for user
        String name = scanner.nextLine();

        // velkom user + spørg om navn
        System.out.println("Hello " + name + "!");
        System.out.println("Please type your age");

        // læs user's alder
        int age = scanner.nextInt();

        // Print alder
        System.out.println("You are " + age + " years old");

        // udregn år til pension - e.ks. 67 
        int yearsToRetirement = 67 - age;
        System.out.println("You have " + yearsToRetirement + " years until retirement");

        // sluk scanner
        scanner.close();
    }
}

