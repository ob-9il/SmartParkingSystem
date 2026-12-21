import java.util.LinkedList;
import java.util.Queue;

public class WaitingQueue {

    private Queue<Car> waitingCars = new LinkedList<>();

    // Add car to waiting queue
    public void addWaitingCar(Car car) {
        waitingCars.add(car);
        System.out.println("Car added to waiting queue!");
    }

    // Display waiting cars
    public void displayQueue() {

        if (waitingCars.isEmpty()) {
            System.out.println("Waiting queue is empty!");
            return;
        }

        for (Car car : waitingCars) {
            car.displayInfo();
            System.out.println("----------------");
        }
    }

    // Remove and return first waiting car
    public Car getNextCar() {
        return waitingCars.poll();
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return waitingCars.isEmpty();
    }
    public boolean containsPlate(String plateNumber) {

        for (Car car : waitingCars) {

            if (car.getPlateNumber().equalsIgnoreCase(plateNumber)) {
                return true;
            }
        }

        return false;
    }
}