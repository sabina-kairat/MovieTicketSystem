
public class Ticket {

    private Film film;
    private Viewer viewer;
    private Cinema cinema;
    private String seatNumber;
    private double price;


    public Ticket(Film film, Viewer viewer, Cinema cinema,
                  String seatNumber, double price) {

        this.film = film;
        this.viewer = viewer;
        this.cinema = cinema;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public Film getFilm() {

        return film;
    }

    public void setFilm(Film film) {

        this.film = film;
    }

    public Viewer getViewer() {

        return viewer;
    }

    public void setViewer(Viewer viewer) {

        this.viewer = viewer;
    }

    public Cinema getCinema() {

        return cinema;
    }

    public void setCinema(Cinema cinema) {

        this.cinema = cinema;
    }

    public String getSeatNumber() {

        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {

        this.seatNumber = seatNumber;
    }

    public double getPrice() {

        return price;
    }

    public void setPrice(double price) {

        this.price = price;
    }

    public void displayTicket() {

        System.out.println("\n===== TICKET INFORMATION =====");

        System.out.println("Viewer: " + viewer.getName());
        System.out.println("Film: " + film.getTitle());
        System.out.println("Cinema: " + cinema.getName());
        System.out.println("Seat: " + seatNumber);

        System.out.printf("Price: %.2f KZT%n", price);

        System.out.println("==============================");
    }
}
