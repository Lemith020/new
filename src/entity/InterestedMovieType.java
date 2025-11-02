package entity;

public class InterestedMovieType {
    private int minimumReleaseYear;
    private int maximumReleaseYear;
    private String genre;
    private String language;


    public void setMinimumReleaseYear(int minimumReleaseYear){
        this.minimumReleaseYear=minimumReleaseYear;

    }
    public void setMaximumReleaseYear(int maximumReleaseYear){
        this.maximumReleaseYear =maximumReleaseYear;
    }
    public void setGenre(String genre){
        this.genre=genre;
    }
    public void setLanguage(String language){
        this.language=language;
    }
    public int getMinimumReleaseYear(){
        return minimumReleaseYear;
    }
    public int getMaximumReleaseYear(){
        return maximumReleaseYear;
    }
    public String getGenre(){
        return genre;
    }
    public String getLanguage(){
        return language;
    }

    public void displayMovieTypeDetails(){
        System.out.println("MINIMUM RELEASE YEAER"+minimumReleaseYear);
        System.out.println("MAXIMUM RELEASE YEAR"+ maximumReleaseYear);
        System.out.println("GENRE"+genre);
        System.out.println("LANGUAGE"+language);

    }
}
