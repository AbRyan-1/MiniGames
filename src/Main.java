import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Pick Game (1,2,3):\n1.Number Guesser\n2.Rock Paper Scissiors\n3.Guess the number");
        int pickedGame = scanner.nextInt();

        if(pickedGame == 1){
            NumberGuesserPicked();
        }
        else if(pickedGame == 2){
            RockPaperScissorsPicked();
        }
        else {
            GuessTheNumberPicked();
        }
        scanner.close();
    }

    static void NumberGuesserPicked() {
        System.out.println("Instructions: \nTake a 4 digit number.\nSum the digits of the number.\nSubtract the sum from the original number.\nNow you should be left with another 4 digit number.\nInput any 3 of the new 4 digit number and I will try to guess the other number.");

        Scanner scanner = new Scanner(System.in);
        NumberGuesser guesser = new NumberGuesser();

        guesser.A = scanner.nextInt();
        guesser.B = scanner.nextInt();
        guesser.C = scanner.nextInt();


        int result = guesser.numGuesser();
        if (result != 0) {
            System.out.println("Your number is: " + result);
        } else System.out.println("Your number is: 0 or 9");
        scanner.close();
    }

    static void RockPaperScissorsPicked(){
        Scanner scanner = new Scanner(System.in);
        RockPaperScissors rockPaperScissors = new RockPaperScissors();
        System.out.print("choose:\n1.Rock\n2.Paper\n3.Scissors\n");
        rockPaperScissors.userChoice = scanner.nextInt();

        rockPaperScissors.runRockPaperScissors();

        scanner.close();
    }

    static void GuessTheNumberPicked(){
        GuessTheNumber guessTheNumber = new GuessTheNumber();
        guessTheNumber.runGuessTheNumber();
    }
}
