import java.util.Random;


public class RockPaperScissors {
    int userChoice;
    int systemChoice;
    String userChoiceInString;
    String systemChoiceInString;
    Random random = new Random();

    public void runRockPaperScissors() {
        systemChoice = random.nextInt(3)+1;

        switch (userChoice){
            case 1:
                userChoiceInString = "Rock";
                break;
            case 2:
                userChoiceInString = "Paper";
                break;
            case 3:
                userChoiceInString = "Scissors";

        }
        switch (systemChoice){
            case 1:
                systemChoiceInString = "Rock";
                break;
            case 2:
                systemChoiceInString = "Paper";
                break;
            case 3:
                systemChoiceInString = "Scissors";
        }
        if (systemChoice == userChoice) {
            System.out.println("User: "+userChoiceInString+"\n"+"System: "+systemChoiceInString);
            System.out.println("Its a tie!");
        } else if (userChoice == 1 && systemChoice == 3 || userChoice == 2 && systemChoice == 1 || userChoice == 3 && systemChoice == 2) {
            System.out.println("User: "+userChoiceInString+"\n"+"System: "+systemChoiceInString);
            System.out.println("User Wins!");
        } else {
            System.out.println("User: "+userChoiceInString+"\n"+"System: "+systemChoiceInString);
            System.out.println("User Loses!");
        }

    }
}


