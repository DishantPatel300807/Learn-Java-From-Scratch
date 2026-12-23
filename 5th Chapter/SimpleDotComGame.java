import java.util.Scanner;

public class SimpleDotComGame {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        int numberOfGuess = 0;
        int start = (int) (Math.random()*7);
        int[] locations = {start, start+1, start+2};

        SimpleDotCom dot = new SimpleDotCom();

        dot.SetLocationCells(locations);

        boolean isAlive = true;
        while (isAlive) {
            System.out.print("Enter a number (0-8) : ");
            String guess = in.nextLine();

            String result = dot.CheckYourself(guess);
            numberOfGuess++;

            if (result.equals("Kill")) {
                isAlive = false;
                System.out.println("You took " + numberOfGuess + " guesses");
            }
        }
    }
}
