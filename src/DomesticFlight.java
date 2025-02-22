public class DomesticFlight extends Flight{
    public DomesticFlight() {
        description = "domestic flight";
    }

    @Override
    double cost() {
        return 3500;
    }
}
