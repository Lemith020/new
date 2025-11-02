
import entity.Movie;
import entity.InterestedMovieType;
import entity.MovieMatcher;



import java.util.Scanner;
public class Main {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter movie name: ");
        String movieName = sc.nextLine();

        System.out.print("Enter movie release year: ");
        int releaseYear = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter movie language: ");
        String language = sc.nextLine();

        System.out.print("Enter number of genres: ");
        int genreCount = sc.nextInt();
        sc.nextLine();

        String[] genres = new String[genreCount];
        for (int i = 0; i < genreCount; i++) {
            System.out.print("Enter genre " + (i + 1) + ": ");
            genres[i] = sc.nextLine();
        }

        Movie movie = new Movie();
        movie.setMovieName(movieName);
        movie.setYear(releaseYear);
        movie.setLanguage(language);
        movie.setGenre(genres);


        System.out.print("Enter preferred language: ");
        String prefLanguage = sc.nextLine();

        System.out.print("Enter minimum release year: ");
        int minYear = sc.nextInt();

        System.out.print("Enter maximum release year: ");
        int maxYear = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter preferred genre: ");
        String prefGenre = sc.nextLine();

        InterestedMovieType interestedMovie = new InterestedMovieType();
        interestedMovie.setLanguage(prefLanguage);
        interestedMovie.setMinimumReleaseYear(minYear);
        interestedMovie.setMaximumReleaseYear(maxYear);
        interestedMovie.setGenre(prefGenre);


        MovieMatcher matcher = new MovieMatcher(movie, interestedMovie);
        matcher.matchAndPrint();

        sc.close();
    }
}