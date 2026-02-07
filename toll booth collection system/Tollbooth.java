import java.util.ArrayList;
import java.util.Scanner;


public class Tollbooth {

    static ArrayList<vehicle> vehicleList = new ArrayList<>();
    static double dailyCollection = 0;

    
    public static void addVehicle(Scanner sc) {

        System.out.println("\nSelect Vehicle Type:");
        System.out.println("1. Bike - ₹50");
        System.out.println("2. Car - ₹100");
        System.out.println("3. Bus - ₹200");
        System.out.println("4. Truck - ₹300");
        System.out.print("Enter option: ");
        int typeChoice = sc.nextInt();

        System.out.print("Enter Vehicle Number: ");
        String vehicleNumber = sc.next();

        double fee = 0;
        String vehicleType = "";

        switch (typeChoice) {
            case 1: vehicleType = "Bike"; fee = 50; break;
            case 2: vehicleType = "Car"; fee = 100; break;
            case 3: vehicleType = "Bus"; fee = 200; break;
            case 4: vehicleType = "Truck"; fee = 300; break;
            default:
                System.out.println("Invalid vehicle type!");
                return;
        }

        System.out.print("Does vehicle have a pass? (yes/no): ");
        String pass = sc.next();
        boolean hasPass = pass.equalsIgnoreCase("yes");

        if (hasPass) {
            fee = fee * 0.5; // 50% discount
            System.out.println("Pass Applied! 50% Discount.");
        }

        vehicle v = new vehicle(vehicleNumber, vehicleType, fee, hasPass);
        vehicleList.add(v);
        dailyCollection += fee;

        System.out.println("Toll Collected Successfully!");
        System.out.println("Toll Fee: ₹" + fee);
    }

    
    public static void viewAllVehicles() {
        if (vehicleList.isEmpty()) {
            System.out.println("No vehicle records found!");
            return;
        }

        System.out.println("\nVehicle Records:");
        System.out.println("----------------------------------");
        for (vehicle v : vehicleList) {
            System.out.println("Number: " + v.vehicleNumber +
                    " | Type: " + v.vehicleType +
                    " | Fee: ₹" + v.tollFee +
                    " | Pass: " + (v.hasPass ? "Yes" : "No"));
        }
    }

   
    public static void searchVehicle(Scanner sc) {
        System.out.print("Enter Vehicle Number to Search: ");
        String searchNo = sc.next();

        for (vehicle v : vehicleList) {
            if (v.vehicleNumber.equalsIgnoreCase(searchNo)) {
                System.out.println("\nVehicle Found!");
                System.out.println("Vehicle Number: " + v.vehicleNumber);
                System.out.println("Vehicle Type: " + v.vehicleType);
                System.out.println("Toll Fee: ₹" + v.tollFee);
                System.out.println("Pass: " + (v.hasPass ? "Yes" : "No"));
                return;
            }
        }
        System.out.println("Vehicle Not Found!");
    }

    public static void showDailyCollection() {
        System.out.println("Total Daily Collection: ₹" + dailyCollection);
    }

    public static void showVehicleCount() {
        System.out.println("Total Vehicles Passed: " + vehicleList.size());
    }

    public static void resetData() {
        vehicleList.clear();
        dailyCollection = 0;
        System.out.println("Booth Data Reset Successfully!");
    }
}

