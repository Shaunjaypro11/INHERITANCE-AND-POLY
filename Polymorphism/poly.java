import java.util.*;

class DeliveryVehicle {
    void deliverPackage(String packageName) {
        System.out.println("Delivering " + packageName + " using a vehicle");
    }
}

class Truck extends DeliveryVehicle {
    void deliverPackage(String packageName) {
        System.out.println("Delivering " + packageName + " using a TRUCK (large capacity)");
    }
}

class Bike extends DeliveryVehicle {
    void deliverPackage(String packageName) {
        System.out.println("Delivering " + packageName + " using a BIKE (medium delivery)");
    }
}

class Drone extends DeliveryVehicle {
    void deliverPackage(String packageName) {
        System.out.println("Delivering " + packageName + " using a DRONE (fast delivery)");
    }
}

public class poly {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter how many objects to deliver: ");
        int num = scan.nextInt();
        scan.nextLine(); 

        for (int i = 0; i < num; i++) {

            System.out.print("\nEnter package name: ");
            String name = scan.nextLine();

            System.out.print("Enter package weight: ");
            double weight = scan.nextDouble();
            scan.nextLine();

            DeliveryVehicle vehicle;

           
            if (weight >= 20) {
                vehicle = new Truck();
            } else if (weight >= 5) {
                vehicle = new Bike();
            } else {
                vehicle = new Drone();
            }

            vehicle.deliverPackage(name);
        }

    }
}