
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        MovieManager manager = new MovieManager();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" MOVIE TICKET RESERVATION SYSTEM");
            System.out.println("================================");

            System.out.println("1. View available films");
            System.out.println("2. View cinemas");
            System.out.println("3. Book a ticket");
            System.out.println("4. View booked tickets");
            System.out.println("5. Compare films");
            System.out.println("6. Search film");
            System.out.println("7. Filter films by genre");
            System.out.println("8. Sort films by price");
            System.out.println("9. Exit");

            System.out.print("\nChoose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n===== AVAILABLE FILMS =====");

                    for (int i = 0; i < manager.getFilmCount(); i++) {
                        System.out.println("\nFilm number: " + (i + 1));
                        System.out.println(manager.getFilm(i));
                    }
                    break;

                case 2:
                    System.out.println("\n===== CINEMAS =====");

                    for (int i = 0; i < manager.getCinemaCount(); i++) {
                        System.out.println("\nCinema number: " + (i + 1));
                        System.out.println(manager.getCinema(i));
                    }
                    break;

                case 3:
                    System.out.print("Enter your name: ");
                    String name = input.nextLine();

                    System.out.print("Enter your age: ");
                    int age = input.nextInt();
                    input.nextLine();

                    if (age <= 0) {
                        System.out.println("Invalid age!");
                        break;
                    }

                    Viewer viewer = new Viewer(name, age);
                    Person person = viewer;
                    person.displayInfo();

                    System.out.println("\nChoose a film:");

                    for (int i = 0; i < manager.getFilmCount(); i++) {
                        System.out.println((i + 1) + ". "
                                + manager.getFilm(i).getTitle());
                    }

                    System.out.print("Enter film number: ");
                    int filmChoice = input.nextInt();
                    input.nextLine();

                    if (filmChoice < 1 || filmChoice > manager.getFilmCount()) {
                        System.out.println("Invalid film choice!");
                        break;
                    }

                    Film selectedFilm = manager.getFilm(filmChoice - 1);

                    System.out.println("\nChoose a cinema:");

                    for (int i = 0; i < manager.getCinemaCount(); i++) {
                        Cinema cinema = manager.getCinema(i);

                        System.out.println((i + 1) + ". "
                                + cinema.getName()
                                + " - Available seats: "
                                + cinema.getAvailableSeats());
                    }

                    System.out.print("Enter cinema number: ");
                    int cinemaChoice = input.nextInt();
                    input.nextLine();

                    if (cinemaChoice < 1 || cinemaChoice > manager.getCinemaCount()) {
                        System.out.println("Invalid cinema choice!");
                        break;
                    }

                    Cinema selectedCinema = manager.getCinema(cinemaChoice - 1);

                    System.out.print("Enter seat number: ");
                    String seat = input.nextLine();

                    if (selectedCinema.bookSeat()) {
                        Ticket ticket = new Ticket(
                                selectedFilm,
                                viewer,
                                selectedCinema,
                                seat,
                                selectedFilm.getPrice()
                        );

                        manager.addTicket(ticket);

                        System.out.println("\nTicket successfully booked!");
                        ticket.displayTicket();

                    } else {
                        System.out.println("Sorry, no seats available!");
                    }
                    break;

                case 4:
                    System.out.println("\n===== BOOKED TICKETS =====");

                    if (manager.getTickets().isEmpty()) {
                        System.out.println("No tickets booked yet.");
                    } else {
                        for (Ticket ticket : manager.getTickets()) {
                            ticket.displayTicket();
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n===== FILM COMPARISON =====");

                    Film film1 = manager.getFilm(0);
                    Film film2 = manager.getFilm(1);

                    System.out.println("Comparing "
                            + film1.getTitle() + " and "
                            + film2.getTitle());

                    if (film1.getDuration() > film2.getDuration()) {
                        System.out.println(film1.getTitle() + " is longer.");
                    } else if (film1.getDuration() < film2.getDuration()) {
                        System.out.println(film2.getTitle() + " is longer.");
                    } else {
                        System.out.println("Both films have the same duration.");
                    }

                    System.out.printf("Price difference: %.2f KZT%n",
                            Math.abs(film1.getPrice() - film2.getPrice()));
                    break;

                case 6:
                    System.out.print("Enter film title: ");
                    String searchTitle = input.nextLine();

                    Film foundFilm = manager.searchFilm(searchTitle);

                    if (foundFilm != null) {
                        System.out.println("Film found:");
                        System.out.println(foundFilm);
                    } else {
                        System.out.println("Film not found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter genre (Sci-Fi, Thriller, Fantasy): ");
                    String genre = input.nextLine();

                    java.util.List<Film> filteredFilms =
                            manager.filterByGenre(genre);

                    if (filteredFilms.isEmpty()) {
                        System.out.println("No films found in this genre.");
                    } else {
                        for (Film film : filteredFilms) {
                            System.out.println(film);
                        }
                    }
                    break;

                case 8:
                    System.out.println("\n===== FILMS SORTED BY PRICE =====");

                    for (Film film : manager.sortByPrice()) {
                        System.out.println(film);
                    }
                    break;

                case 9:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
            }

        } while (choice != 9);

        input.close();
    }
}
