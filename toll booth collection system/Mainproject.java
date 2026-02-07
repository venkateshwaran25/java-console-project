import java.util.Scanner;

	// Main class
	public class Mainproject {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("\n===== TOLL BOOTH COLLECTION SYSTEM =====");
	            System.out.println("1. Add Vehicle & Collect Toll");
	            System.out.println("2. View All Vehicle Records");
	            System.out.println("3. Search Vehicle by Number");
	            System.out.println("4. Show Daily Collection");
	            System.out.println("5. Show Vehicle Count");
	            System.out.println("6. Reset Booth Data");
	            System.out.println("7. Exit");
	            System.out.print("Enter your choice: ");

	            choice = sc.nextInt();

	            switch (choice) {
	                case 1: Tollbooth.addVehicle(sc); break;
	                case 2: Tollbooth.viewAllVehicles(); break;
	                case 3: Tollbooth.searchVehicle(sc); break;
	                case 4: Tollbooth.showDailyCollection(); break;
	                case 5: Tollbooth.showVehicleCount(); break;
	                case 6: Tollbooth.resetData(); break;
	                case 7: System.out.println("Thank you! System Closed."); break;
	                default: System.out.println("Invalid choice! Try again.");
	            }

	        } while (choice != 7);

	        sc.close();
	    }
	}


