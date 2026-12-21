public class Car {

    private String plateNumber;
    private String driverName;
    private String carType;

    public Car(String plateNumber,
               String driverName,
               String carType) {

        this.plateNumber = plateNumber;
        this.driverName = driverName;
        this.carType = carType;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getCarType() {
        return carType;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public void setCarType(String carType) {
        this.carType = carType;
    }

    public void displayInfo() {
        System.out.println("Plate Number: " + plateNumber);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Car Type: " + carType);
    }
}