//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Create a new flight object
        Flight myFlight = new Flight("E701", "London", "Tokyo", 2);

        //booking seats.
        myFlight.bookSeats(); // should work
        myFlight.bookSeats(); // should work
        myFlight.bookSeats(); // Should be full.

    }
}