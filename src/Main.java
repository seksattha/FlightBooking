public class Main {
    public static void main(String[] args) {
//        Flight aEconomyDomestic = new DomesticFlight();
//        System.out.println(aEconomyDomestic.getDescription());
//        System.out.println(aEconomyDomestic.cost());
//
//        aEconomyDomestic.showInformation();
//
//        Flight aEconomyInternational = new InternationFlight();
//        System.out.println(aEconomyInternational.getDescription());
//        System.out.println(aEconomyInternational.cost());
//
//        aEconomyDomestic = new BusinessFlightDecorator(aEconomyDomestic);
//        System.out.println(aEconomyDomestic.getDescription());
//        System.out.println(aEconomyDomestic.cost());
//        aEconomyDomestic.showInformation();

        FlightFactory InterFlight = new InternationalFlightFactory();
        FlightFactory domesticFlight = new DomesticFlightFactory();

        InterFlight.bookFlight("premium");
        InterFlight.bookFlight("business");
        InterFlight.bookFlight("first");

        domesticFlight.bookFlight("premium");
        domesticFlight.bookFlight("business");
        domesticFlight.bookFlight("first");


    }
}