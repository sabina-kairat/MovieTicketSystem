import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MovieManager {

    private ArrayList<Film> films;
    private ArrayList<Cinema> cinemas;
    private ArrayList<Ticket> tickets;

    public MovieManager() {
        films = new ArrayList<>();
        cinemas = new ArrayList<>();
        tickets = new ArrayList<>();

        films.add(new Film("Interstellar", "Sci-Fi", 169, 2500));
        films.add(new Film("Inception", "Thriller", 148, 3000));
        films.add(new Film("Avatar", "Fantasy", 162, 2800));

        cinemas.add(new Cinema("Astana Cinema", "Astana", 50));
        cinemas.add(new Cinema("Mega Cinema", "Astana", 30));
    }

    public int getFilmCount() {
        return films.size();
    }

    public Film getFilm(int index) {
        return films.get(index);
    }

    public int getCinemaCount() {
        return cinemas.size();
    }

    public Cinema getCinema(int index) {
        return cinemas.get(index);
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public List<Ticket> getTickets() {
        return Collections.unmodifiableList(tickets);
    }

    public Film searchFilm(String title) {
        for (Film film : films) {
            if (film.getTitle().equalsIgnoreCase(title)) {
                return film;
            }
        }
        return null;
    }

    public List<Film> filterByGenre(String genre) {
        ArrayList<Film> result = new ArrayList<>();

        for (Film film : films) {
            if (film.getGenre().equalsIgnoreCase(genre)) {
                result.add(film);
            }
        }

        return result;
    }

    public List<Film> sortByPrice() {
        ArrayList<Film> result = new ArrayList<>(films);

        result.sort(Comparator.comparingDouble(Film::getPrice));

        return result;
    }
}
