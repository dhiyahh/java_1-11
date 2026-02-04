import java.io.PrintStream;

class AirVehicle extends Vehicle {
   private int engines;

   public AirVehicle(int var1, String var2, double var3, int var5, int var6) {
      super(var1, var2, var3, var5);
      this.engines = var6;
   }

   public void move() {
      PrintStream var10000 = System.out;
      String var10001 = this.getName();
      var10000.println(
         var10001 + " is flying with "
         + this.engines
         + " engines at the speed of "
         + this.getSpeed()
         + " km/h"
      );
   }

   public double calculateFuelConsumption(double var1) {
      return var1 / (double)this.getSpeed();
   }
}