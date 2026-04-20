import java.util.Scanner;
import java.util.Random;

public class FamousQuotes {

    public static void main(String[] args) {

        String[] quotes = {
                "The only limit to our realization of tomorrow is our doubts of today.",
                "In the middle of difficulty lies opportunity.",
                "Success is not final, failure is not fatal.",
                "Life is what happens when you're busy making other plans.",
                "The journey of a thousand miles begins with one step.",
                "You miss 100% of the shots you don't take.",
                "Be yourself; everyone else is already taken.",
                "The purpose of our lives is to be happy.",
                "Do what you can, with what you have, where you are.",
                "Happiness depends upon ourselves."
        };

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        boolean running = true;

        while (running) {
            System.out.println("\nChoose a quote number (1–10), or type 0 for a random quote:");
            System.out.print("> ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                if (choice == 0) {
                    int index = random.nextInt(quotes.length);
                    System.out.println("\nRandom Quote:");
                    System.out.println(quotes[index]);
                } else if (choice >= 1 && choice <= 10) {
                    System.out.println("\nQuote #" + choice + ":");
                    System.out.println(quotes[choice - 1]);
                } else {
                    System.out.println("Please enter a number between 0 and 10.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }

            System.out.println("\nWould you like another quote? (y/n)");
            System.out.print("> ");
            String again = scanner.nextLine().trim().toLowerCase();

            if (!again.equals("y")) {
                running = false;
            }
        }

        System.out.println("\nGoodbye!");
        scanner.close();
    }
}
