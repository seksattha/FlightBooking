public abstract class Flight {
    String description;
    abstract double cost();

    public String getDescription() {
        return description;
    }

    public void showInformation() {
        System.out.println("\n" + "You've selected :" + getDescription()  + "\nprice : " + cost() );
    }
}
