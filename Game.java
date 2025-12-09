import java.util.Random;
import java.util.Scanner;

public class Game {
    private final String secretWord;
    private final Scanner sc;
    private final String[] secretsArray = {"march", "spare", "chair", "churn", "ghost", "close", "quick", "clove", "trail", "rails", "drums", "court", "drive", "marks"};
    private String revealed;
    private boolean solved = false;
    private int guesses = 0;
    private String guess;

    public Game(){
        Random r = new Random();
        int secretIndex = r.nextInt(secretsArray.length);
        secretWord = secretsArray[secretIndex];
        sc = new Scanner(System.in);
        
    }

    public void makeGuess(){
        System.out.println("Please make a five letter guess: ");
        String temp = sc.nextLine();

        guess = temp.toLowerCase();

    }

    public void computeGuess(String guess){

        String temp = "";


        for (int i = 0; i < guess.length(); i++){
            if(guess.length()>5){
                guess = guess.substring(0,5);
            }
            if(secretWord.contains(guess.substring(i, i+1))){
                if (guess.substring(i, i+1).equals(secretWord.substring(i, i+1))){
                    temp += guess.substring(i, i+1);
                }
                else {
                    temp += "?";
                }
            }
            else {
                temp += "_";
            }
        }
        while(temp.length() < 5){
            temp += "_";
        }
        revealed = temp;
        if (revealed.equals(secretWord)){
            solved = true;
        }
        guesses ++;
        System.out.println("Guess: " + guess);
        System.out.println("Result: " + revealed);
    }

    public void play(){
        System.out.println("Welcome to my word guessing game. The goal is to try to guess a five letter word. A letter in the result means that the secret contains that letter at that location, a '?' means that the secret contains that letter at a different index, and a '_' means that the letter in your guess is not in the secret word.");

        while (!solved && guesses < 6){
            makeGuess();
            computeGuess(guess);
        }

        if(solved && guesses <= 6){
            System.out.println("Congratulations, you won!");
        }
        else{
            System.out.println("Good effort, but you lost. The secret word was " + secretWord + ".");
        }
    }
}