public class Film {
    private String title;
    private String genre;
    private int duration;
    private double price;


    public Film(String title, String genre, int duration, double price) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {

        return genre;
    }

    public void setGenre(String genre) {

        this.genre = genre;
    }

    public int getDuration() {

        return duration;
    }

    public void setDuration(int duration) {

        this.duration = duration;
    }

    public double getPrice() {

        return price;
    }

    public void setPrice(double price) {

        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Film: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " minutes");
        System.out.printf("Price: %.2f KZT%n", price);
    }
}
