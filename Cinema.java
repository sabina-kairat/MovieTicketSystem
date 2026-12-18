public class Cinema {
    private String name;
    private String address;
    private int availableSeats;

    public Cinema(String name, String address, int availableSeats){
        this.name = name;
        this.address = address;
        this.availableSeats = availableSeats;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public int getAvailableSeats(){
        return availableSeats;
    }
    public void setAvailableSeats(int availableSeats){
        this.availableSeats = availableSeats;
    }
    public void displayInfo(){
        System.out.println("Cinema:" + name);
        System.out.println("Address:" + address);
        System.out.println("Available seats:" + availableSeats);
    }
    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        } else {
            return false;
        }
    } }