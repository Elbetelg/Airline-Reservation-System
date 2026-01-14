public class Flight {
    // Attributes(the data we want to store).
    private String flightNumber;
    private String origin;
    private String destination;
    private int totalCapacity;
    private int seatsBooked;

    // Constructor( this creates the flight).
    public Flight(String flightNumber, String origin, String destination, int totalCapacity){
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.totalCapacity = totalCapacity;
        this.seatsBooked = 0; // new flights start empty.
    }

    // a method to see if the flight is full.
    public boolean isFull(){
        return seatsBooked >= totalCapacity;
    }

    // a method to book a seat.
    public void bookSeats(){
        if(!isFull()){
            seatsBooked++;
            System.out.println("Seat booked on: " + flightNumber);
        } else{
            System.out.println("Flight " + flightNumber + " is full!");
        }
    }
}
