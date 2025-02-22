public class DomesticFlight extends Flight{
    public DomesticFlight() {
        description = "เที่ยวบินภายในประเทศ";
    }

    @Override
    double cost() {
        return 3500;
    }
}
