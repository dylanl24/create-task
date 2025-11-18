import java.util.Random;
import java.util.Scanner;

public class Game {
    private String secretWord;
    private Scanner sc;
    private String[] secretsArray = {"march", "spare", "chair", "churn", "ghost", "close", "quick", "clove", "trail", "rails"};
    private String result = "-----";
    private boolean solved = false;
    private String guess;

    public Game(){
        Random r = new Random();
        int secretIndex = r.nextInt(secretsArray.length);
        secretWord = secretsArray[secretIndex];
    }

    public void makeGuess(){
        System.out.println("Please make your guess: ");
        guess = sc.nextLine();
    }

    public void returnResult(){
        for (int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){

            }
        }
    }

    public void play(){
        makeGuess();
    }
}
