public class DomesticFlightFactory extends FlightFactory{
    //ตรงนี้ไม่ต้องตกใจทำไมไม่มี Constructor class มันมีหน้าที่ไว้สร้างสร้าง Class อื่นๆ
    @Override
    Flight createFlight(String type) {
        if (type.equals("premium")) {
            return new PremiumFlightDecorator(new DomesticFlight());
        } else if (type.equals("business")) {
            return new BusinessFlightDecorator(new DomesticFlight());
        } else if (type.equals("first")) {
            return new FirstFlightDecorator(new DomesticFlight());
        } else {
            return null;
        }
    }
}
