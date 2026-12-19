class Movie {
    String title;
    String genre;
    int rating;

    void playIt() {
        System.out.println("Playing The Movie");
        System.out.println("Title : " + title);
        System.out.println("Genre : " + genre);
        System.out.println("Rating : " + rating);
    }
}

public  class MovieTestDrive {

    public static void main (String[] args) {
        Movie one = new Movie();
        one.title = "Gone with the stock";
        one.genre = "Tragic";
        one.rating = -2;
        Movie two = new Movie();
        two.title = "John Wick: Chapter 2";
        two.genre = "Fight";
        two.rating = 10;
        Movie three = new Movie();
        three.title = "Byte Club";
        three.genre = "Tragic but ultimately uplofting";
        three.rating = 127;

        one.playIt();
    }
}
