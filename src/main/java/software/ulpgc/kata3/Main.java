package software.ulpgc.kata3;

import software.ulpgc.kata3.io.RemoteMovieLoader;
import software.ulpgc.kata3.model.Movie;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new RemoteMovieLoader().loadAll();
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}
