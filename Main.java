public class Main {
    public static void main(String[] args) {
        AirVehicle pesawat = new AirVehicle();
        pesawat.move();
        System.out.println("Jumlah sayap: " + pesawat.wings);
    }
}