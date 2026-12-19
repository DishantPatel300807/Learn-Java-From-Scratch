import java.util.Scanner;

class Player {
    int player1;
        Scanner number = new Scanner(System.in);

    int guess() {
        System.out.println("Enter a number to guess : ");
        int guessedNum = number.nextInt();
        return guessedNum;
    }
}

class GuessGame {

    Player p1;

    public void StartGame() {
        // Start Game Code
        p1 = new Player();

        int guessp1 = 0;

        boolean p1isRight = false;
        
        while (true) {
            int targetNumber = (int) (Math.random()*10);
            System.out.println("Thinking of a number between 0 and 9 ...");
            guessp1 = p1.guess();
            System.out.println("You guessed " + guessp1);

            if (guessp1 == targetNumber) {
                p1isRight = true;
            }
            if (p1isRight) {
                System.out.println("You got it right!");
                System.out.println("Game Over");
                break;
            } else {
                System.out.println("The number to guess was " + targetNumber + ". Better luck next time.");
            }
        }
    }
}

public class GuessLauncher {

    // Code
    public static void main (String[] args) {
        GuessGame game = new GuessGame();
        game.StartGame();
    }
}