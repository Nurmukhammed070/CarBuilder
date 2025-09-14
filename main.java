//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class main {
    public static void main(String[] args) {
        Car sportsCar = new Car.Builder()
                .setSeats(2)
                .setEngine(new Engine("V8 Turbo"))
                .enableGPS()
                .enableTripComputer()
                .build();

        System.out.println(sportsCar);
    }
}