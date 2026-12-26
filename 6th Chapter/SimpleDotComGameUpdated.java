import java.util.ArrayList;
import java.util.Scanner;

public class SimpleDotComGameUpdated {
    public static void main(String[] args) {
        ArrayList<String> locations = new ArrayList<String>();
        int start = (int) (Math.random()*7);
        SimpleDotComUpdated dot = new SimpleDotComUpdated();
        Scanner in = new Scanner(System.in);
        int numberOfGuess = 0;

        locations.add("" + start);
        locations.add("" + (start+1));
        locations.add("" + (start+2));
        dot.setLocationCells(locations);

        boolean isAlive = true;
        while (isAlive) {
            System.out.print("Enter your guess : ");
            String guess = in.nextLine();

            String result = dot.checkYourself(guess);
            numberOfGuess++;

            if(result.equals("kill")) {
                isAlive = false;
                System.out.println("Number of guesses took " + numberOfGuess);
            }
        }
    }
}