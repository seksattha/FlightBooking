public class InternationFlight extends Flight {

    public InternationFlight() {
        description = "International Flight";
    }

    @Override
    double cost() {
        return 10500;
    }
}
