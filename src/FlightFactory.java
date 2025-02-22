public abstract class FlightFactory {
    public Flight bookFlight(String type) {
        Flight flight;
        flight = createFlight(type);
        flight.showInformation();
        return flight;
    }

    abstract Flight createFlight(String type);
}
