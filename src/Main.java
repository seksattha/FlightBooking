public class Main {
    public static void main(String[] args) {
        Flight aEconomyDomestic = new DomesticFlight();
        System.out.println(aEconomyDomestic.getDescription());
        System.out.println(aEconomyDomestic.cost());

        aEconomyDomestic.showInformation();

        Flight aEconomyInternational = new InternationFlight();
        System.out.println(aEconomyInternational.getDescription());
        System.out.println(aEconomyInternational.cost());

        aEconomyDomestic = new BusinessFlightDecorator(aEconomyDomestic);
        System.out.println(aEconomyDomestic.getDescription());
        System.out.println(aEconomyDomestic.cost());
        aEconomyDomestic.showInformation();


    }
}