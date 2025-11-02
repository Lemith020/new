package entity;

public class Movie {
    private int releaseYear;
    private String MovieName;
    private String[] genre;
    private String language;




    public void setYear(int releaseYear) {

        this.releaseYear =releaseYear ;
    }

    public void setMovieName(String MovieName) {
        this.MovieName = MovieName;


    }

    public void setGenre(String[] genre) {
        this.genre = genre;

    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getYear() {

        return releaseYear;
    }

    public String getMovieName() {

        return MovieName;
    }

    public String[] getGenre() {

        return genre;
    }

    public String getLanguage() {

        return language;
    }






        public void displayMovieDetails() {

            System.out.println("Movie Name:"+MovieName);
            System.out.println("Release Year:"+releaseYear);
            System.out.println("Language:"+language);
            System.out.print("Genre:");

                if(genre!=null){
                    for(String g:genre){

                        System.out.println(g+" ");

                    }
                    System.out.println();
                }



            System.out.println();





        }



}



