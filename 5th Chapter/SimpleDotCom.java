public  class SimpleDotCom {

    int[] locationCells;
    int numberOfHits = 0;

    public void SetLocationCells(int[] locs) {
       locationCells = locs; 
    }

    public String CheckYourself(String stringGuess) {

        int guess = Integer.parseInt(stringGuess);
        String result = "miss";

        for (int cells : locationCells) {
            if (guess == cells) {
                result = "hit";
                numberOfHits++;
                break;
            }
        }

        if (numberOfHits == locationCells.length) {
            result = "Kill";
        }
        System.out.println("You got a " + result + "!");
        return result;
    }
}