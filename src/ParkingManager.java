import java.util.ArrayList;

public class ParkingManager {

    private ArrayList<Car> cars = new ArrayList<>();

    private WaitingQueue waitingQueue = new WaitingQueue();

    private ParkingHistory history = new ParkingHistory();

    private final int CAPACITY = 5;

    // 1. Add a new car
    public void addCar(Car car) {

        if (searchCar(car.getPlateNumber()) != null ||
                waitingQueue.containsPlate(car.getPlateNumber())) {

            System.out.println("Car already exists!");
            return;
        }

        if (cars.size() < CAPACITY) {

            cars.add(car);

            history.addHistory(
                    "Car entered: " + car.getPlateNumber()
            );

            System.out.println("Car parked successfully!");

        } else {

            waitingQueue.addWaitingCar(car);

            history.addHistory(
                    "Car waiting: " + car.getPlateNumber()
            );

            System.out.println("Parking is full. Car added to queue!");
        }
    }

    // 2. Display all parked cars
    public void displayCars() {

        if (cars.isEmpty()) {
            System.out.println("No cars parked!");
            return;
        }

        System.out.println("\n===== PARKED CARS =====");

        for (Car car : cars) {
            car.displayInfo();
            System.out.println("----------------");
        }
    }

    // 3. Search for a car
    public Car searchCar(String plateNumber) {

        for (Car car : cars) {

            if (car.getPlateNumber().equalsIgnoreCase(plateNumber)) {
                return car;
            }
        }

        return null;
    }

    // 4. Update car information
    public void updateCar(String plateNumber,
                          String newDriverName,
                          String newCarType) {

        Car car = searchCar(plateNumber);

        if (car != null) {

            car.setDriverName(newDriverName);
            car.setCarType(newCarType);

            history.addHistory(
                    "Car information updated: " + plateNumber
            );

            System.out.println("Car updated successfully!");

        } else {
            System.out.println("Car not found!");
        }
    }

    // 5. Delete a car
    public void deleteCar(String plateNumber) {

        Car car = searchCar(plateNumber);

        if (car != null) {

            cars.remove(car);

            history.addHistory(
                    "Car exited: " + car.getPlateNumber()
            );

            System.out.println("Car removed successfully!");

            // Move next waiting car to parking
            if (!waitingQueue.isEmpty()) {

                Car nextCar = waitingQueue.getNextCar();

                cars.add(nextCar);

                history.addHistory(
                        "Car entered from queue: " +
                                nextCar.getPlateNumber()
                );

                System.out.println(
                        "Waiting car entered parking:"
                );

                nextCar.displayInfo();
            }

        } else {

            System.out.println("Car not found!");
        }
    }

    // 6. Display waiting queue
    public void displayWaitingQueue() {

        waitingQueue.displayQueue();
    }

    // 7. Display available slots
    public void displayAvailableSlots() {

        System.out.println(
                "Available slots: " + (CAPACITY - cars.size())
        );
    }

    // 8. Display parking history
    public void displayHistory() {

        history.displayHistory();
    }
}