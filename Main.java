import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Film film1 = new Film("Interstellar", "Sci-Fi", 169, 2500);
        Film film2 = new Film("Inception", "Thriller", 148, 3000);
        Film film3 = new Film("Avatar", "Fantasy", 162, 2800);

        Film[] films  = {film1, film2, film3};

        Cinema cinema1 = new Cinema("Astana Cinema", "Astana", 50);
        Cinema cinema2 = new Cinema("Mega Cinema", "Astana", 30);


        Cinema[] cinemas = {cinema1, cinema2};

        Ticket[] tickets = new Ticket[100];

        int ticketCount = 0;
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
            System.out.println("6. Exit");

            System.out.print("\nChoose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n===== AVAILABLE FILMS =====");

                    for (int i = 0; i < films.length; i++) {
                        System.out.println("\nFilm number: " + (i + 1));
                        films[i].displayInfo();
                    }

                    break;

                case 2:

                    System.out.println("\n===== CINEMAS =====");

                    for (int i = 0; i < cinemas.length; i++) {
                        System.out.println("\nCinema number: " + (i + 1));
                        cinemas[i].displayInfo();
                    }

                    break;

                case 3:

                    if (ticketCount >= tickets.length) {
                        System.out.println("Ticket storage is full!");
                        break;
                    }

                    System.out.print("Enter your name: ");
                    String name = input.nextLine();

                    System.out.print("Enter your age: ");
                    int age = input.nextInt();
                    input.nextLine();

                    if (age < 0) {
                        System.out.println("Invalid age!");
                        break;
                    }

                    Viewer viewer = new Viewer(name, age);

                    System.out.println("\nChoose a film:");

                    for (int i = 0; i < films.length; i++) {
                        System.out.println((i + 1) + ". "
                                + films[i].getTitle());
                    }

                    System.out.print("Enter film number: ");
                    int filmChoice = input.nextInt();
                    input.nextLine();

                    if (filmChoice < 1 || filmChoice > films.length) {
                        System.out.println("Invalid film choice!");
                        break;
                    }

                    Film selectedFilm = films[filmChoice - 1];

                    System.out.println("\nChoose a cinema:");

                    for (int i = 0; i < cinemas.length; i++) {
                        System.out.println((i + 1) + ". "
                                + cinemas[i].getName()
                                + " - Available seats: "
                                + cinemas[i].getAvailableSeats());
                    }

                    System.out.print("Enter cinema number: ");
                    int cinemaChoice = input.nextInt();
                    input.nextLine();

                    if (cinemaChoice < 1 || cinemaChoice > cinemas.length) {
                        System.out.println("Invalid cinema choice!");
                        break;
                    }

                    Cinema selectedCinema = cinemas[cinemaChoice - 1];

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

                        tickets[ticketCount] = ticket;
                        ticketCount++;

                        System.out.println("\nTicket successfully booked!");

                        ticket.displayTicket();

                    } else {

                        System.out.println("Sorry, no seats available!");

                    }

                    break;

                case 4:

                    System.out.println("\n===== BOOKED TICKETS =====");

                    if (ticketCount == 0) {
                        System.out.println("No tickets booked yet.");
                    } else {

                        for (int i = 0; i < ticketCount; i++) {
                            tickets[i].displayTicket();
                        }
                    }

                    break;

                case 5:

                    System.out.println("\n===== FILM COMPARISON =====");

                    System.out.println("Comparing "
                            + film1.getTitle() + " and "
                            + film2.getTitle());

                    if (film1.getDuration() > film2.getDuration()) {

                        System.out.println(film1.getTitle()
                                + " is longer.");

                    } else if (film1.getDuration() < film2.getDuration()) {

                        System.out.println(film2.getTitle()
                                + " is longer.");

                    } else {

                        System.out.println("Both films have the same duration.");

                    }

                    if (film1.getTitle().equals(film2.getTitle())) {
                        System.out.println("Both films have the same title.");
                    } else {
                        System.out.println("The films have different titles.");
                    }

                    System.out.printf("Price difference: %.2f KZT%n",
                            Math.abs(film1.getPrice() - film2.getPrice()));

                    break;

                case 6:

                    System.out.println("Thank you for using our system!");

                    break;

                default:

                    System.out.println("Invalid option! Try again.");

            }

        } while (choice != 6);

        input.close();
    }
}
