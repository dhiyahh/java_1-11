public class Main {
   public static void main(String[] args) {
      Vehicle plane = new AirVehicle(
         180,
         "Airplane",
         5000.0,
         900,
         2
      );

      plane.move();
      double fuel = plane.calculateFuelConsumption(1500);
      System.out.println("Fuel consumption: " + fuel);
   }
}