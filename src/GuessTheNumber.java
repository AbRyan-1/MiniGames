import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    Random random = new Random();
    int userGuess;
    int theNumber;

    public void runGuessTheNumber(){
        System.out.println("Guess the selected number.\nRange is 0 to 100.");
        theNumber = random.nextInt(100);

        Scanner scanner = new Scanner(System.in);

        userGuess = scanner.nextInt();

        while (userGuess != theNumber){
            if (userGuess > theNumber){
                System.out.println("The number is lower, try again.");
                userGuess = scanner.nextInt();
            }
            else if (userGuess < theNumber) {
                System.out.println("The number is higher, try again.");
                userGuess = scanner.nextInt();

            }
        }
        System.out.println("Congratulations! you found the number! its "+ theNumber);


    }
}

