public abstract class FlightFactory {
    public Flight bookFlight(String type) {
        Flight flight;
        //ตรงนี้จะไปเรียกมาอีกที
        flight = createFlight(type);
        flight.showInformation();
        return flight;
    }

    abstract Flight createFlight(String type);
}
