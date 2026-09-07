public class TestVehicle {
    public static void main(String[] args) {
        

        System.out.println("Creating a vehicle with a 10,000kg maximum load.");
        Vehicle vehicle = new  Vehicle(10000.0);

        System.out.println("Add box #1 (500kg)");
        vehicle.load = vehicle.load + 500.0;

        System.out.println("Add box #2 (250kg)");
        vehicle.load = vehicle.load + 250.0;

        System.out.println("Add box #3 (50kg)");
        vehicle.load = vehicle.load + 5000.0;

        System.out.println("Add box #4 (4000kg)");
        vehicle.load = vehicle.load + 4000.0;

        System.out.println("Add box #5 (30kg)");
        vehicle.load = vehicle.load + 300.0;

        System.out.println("Vehicle load is " + vehicle.getLoad() + " kg");

    }
}
