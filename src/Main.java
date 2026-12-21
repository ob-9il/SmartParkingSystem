import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ParkingManager manager = new ParkingManager();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      SMART PARKING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add New Car");
            System.out.println("2. Display All Cars");
            System.out.println("3. Search for a Car");
            System.out.println("4. Update Car Information");
            System.out.println("5. Delete / Exit Car");
            System.out.println("6. Display Available Slots");
            System.out.println("7. Display Waiting Queue");
            System.out.println("8. Display Parking History");
            System.out.println("0. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                // 1. Add Car
                case 1:

                    System.out.print("Enter Plate Number: ");
                    String plate = input.nextLine();

                    System.out.print("Enter Driver Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Car Type: ");
                    String type = input.nextLine();

                    Car car = new Car(plate, name, type);

                    manager.addCar(car);

                    break;

                // 2. Display Cars
                case 2:

                    manager.displayCars();

                    break;

                // 3. Search Car
                case 3:

                    System.out.print("Enter Plate Number: ");
                    plate = input.nextLine();

                    Car found = manager.searchCar(plate);

                    if (found != null) {

                        System.out.println("\nCar Found:");
                        found.displayInfo();

                    } else {

                        System.out.println("Car not found!");
                    }

                    break;

                // 4. Update Car
                case 4:

                    System.out.print("Enter Plate Number: ");
                    plate = input.nextLine();

                    System.out.print("Enter New Driver Name: ");
                    name = input.nextLine();

                    System.out.print("Enter New Car Type: ");
                    type = input.nextLine();

                    manager.updateCar(plate, name, type);

                    break;

                // 5. Delete Car
                case 5:

                    System.out.print("Enter Plate Number: ");
                    plate = input.nextLine();

                    manager.deleteCar(plate);

                    break;

                // 6. Available Slots
                case 6:

                    manager.displayAvailableSlots();

                    break;

                // 7. Waiting Queue
                case 7:

                    manager.displayWaitingQueue();

                    break;

                // 8. Parking History
                case 8:

                    manager.displayHistory();

                    break;

                // Exit
                case 0:

                    System.out.println(
                            "Thank you for using Smart Parking System!"
                    );

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}