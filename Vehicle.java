abstract class Vehicle {
   private int seats;
   private String name;
   private double fuels;
   private int speed;

   public Vehicle(int var1, String var2, double var3, int var5) {
      this.seats = var1;
      this.name = var2;
      this.fuels = var3;
      this.speed = var5;
   }

   public int getSeats() {
      return this.seats;
   }

   public String getName() {
      return this.name;
   }

   public double getFuels() {
      return this.fuels;
   }

   public int getSpeed() {
      return this.speed;
   }

   public void setSeats(int var1) {
      this.seats = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setFuels(double var1) {
      this.fuels = var1;
   }

   public void setSpeed(int var1) {
      this.speed = var1;
   }

   public abstract void move();

   public abstract double calculateFuelConsumption(double var1);
}