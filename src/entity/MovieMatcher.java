package entity;

import entity.Movie;
import entity.InterestedMovieType;


public class MovieMatcher {
    private final Movie movie;
    private final InterestedMovieType interestedMovie;
    public MovieMatcher(Movie movie , InterestedMovieType interestedMovie){
        this.interestedMovie = interestedMovie ;
        this.movie = movie;

    }
    private boolean languageChecker(){
        return movie.getLanguage().equalsIgnoreCase(interestedMovie.getLanguage());



    }
    private boolean releaseChecker(){
        int year= movie.getYear();

        return year >= interestedMovie.getMinimumReleaseYear() && year <= interestedMovie.getMaximumReleaseYear();

    }
    private boolean genreChecker(){

        String[] arr=movie.getGenre();
        String interestedGenre = interestedMovie.getGenre();
        for (String g:arr){
            if(g.equalsIgnoreCase(interestedGenre)){
                return true;
            }


    }
        return false;
    }
    public void validation() {
        if (languageChecker() && releaseChecker() && genreChecker()) {
            System.out.println("This movie satisfies the user's preferences.");
        } else {
            System.out.println("This movie does NOT satisfy the user's preferences.");
        }
    }

    public void matchAndPrint() {
        if (languageChecker() && releaseChecker() && genreChecker()) {
            System.out.println("----------------------------------------------------------------------------");
            System.out.println("This movie is suitable for you!");
            System.out.println("----------------------------------------------------------------------------");
        } else {
            System.out.println("----------------------------------------------------------------------------");
            System.out.println("This movie is not suitable for you.");
            System.out.println("----------------------------------------------------------------------------");
        }
    }




}
