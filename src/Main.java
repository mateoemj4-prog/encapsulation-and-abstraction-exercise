import java.util.ArrayList;
import java.util.Scanner;

abstract class Vehicle {

    private String plateNumber;
    private String model;
    private double baseRatePerDay;
    private boolean available;

    public Vehicle(String plateNumber, String model, double baseRatePerDay) {
        setPlateNumber(plateNumber);
        setModel(model);
        setBaseRatePerDay(baseRatePerDay);
        this.available = true;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        if (plateNumber == null || !plateNumber.matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException(
                    "Plate number must contain letters and numbers only."
            );
        }

        this.plateNumber = plateNumber.toUpperCase();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model cannot be empty.");
        }

        this.model = model.trim();
    }

    public double getBaseRatePerDay() {
        return baseRatePerDay;
    }

    public void setBaseRatePerDay(double baseRatePerDay) {
        if (baseRatePerDay <= 0) {
            throw new IllegalArgumentException(
                    "Base rate per day must be greater than zero."
            );
        }

        this.baseRatePerDay = baseRatePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void rentVehicle() {
        available = false;
    }

    public void returnVehicle() {
        available = true;
    }

    public String getAvailabilityStatus() {
        return available ? "Available" : "Rented";
    }

    public abstract double calculateRentalCost(int numberOfDays);

    public abstract String getVehicleType();

    public abstract String getAdditionalDetail();
}

class Car extends Vehicle {

    private int numberOfSeats;

    public Car(
            String plateNumber,
            String model,
            double baseRatePerDay,
            int numberOfSeats
    ) {
        super(plateNumber, model, baseRatePerDay);
        setNumberOfSeats(numberOfSeats);
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException(
                    "Number of seats must be greater than zero."
            );
        }

        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public double calculateRentalCost(int numberOfDays) {
        return getBaseRatePerDay() * numberOfDays;
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    @Override
    public String getAdditionalDetail() {
        return numberOfSeats + " seat(s)";
    }
}

class Motorcycle extends Vehicle {

    private int engineDisplacement;

    public Motorcycle(
            String plateNumber,
            String model,
            double baseRatePerDay,
            int engineDisplacement
    ) {
        super(plateNumber, model, baseRatePerDay);
        setEngineDisplacement(engineDisplacement);
    }

    public int getEngineDisplacement() {
        return engineDisplacement;
    }

    public void setEngineDisplacement(int engineDisplacement) {
        if (engineDisplacement <= 0) {
            throw new IllegalArgumentException(
                    "Engine displacement must be greater than zero."
            );
        }

        this.engineDisplacement = engineDisplacement;
    }

    @Override
    public double calculateRentalCost(int numberOfDays) {
        return getBaseRatePerDay() * numberOfDays;
    }

    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }

    @Override
    public String getAdditionalDetail() {
        return engineDisplacement + " cc";
    }
}

class Van extends Vehicle {

    private static final double DRIVER_FEE = 500.00;
    private int cargoCapacity;

    public Van(
            String plateNumber,
            String model,
            double baseRatePerDay,
            int cargoCapacity
    ) {
        super(plateNumber, model, baseRatePerDay);
        setCargoCapacity(cargoCapacity);
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    public void setCargoCapacity(int cargoCapacity) {
        if (cargoCapacity <= 0) {
            throw new IllegalArgumentException(
                    "Cargo capacity must be greater than zero."
            );
        }

        this.cargoCapacity = cargoCapacity;
    }

    @Override
    public double calculateRentalCost(int numberOfDays) {
        return (getBaseRatePerDay() * numberOfDays) + DRIVER_FEE;
    }

    @Override
    public String getVehicleType() {
        return "Van";
    }

    @Override
    public String getAdditionalDetail() {
        return cargoCapacity + " kg";
    }
}

class VehicleRentalSystem {

    private final ArrayList<Vehicle> vehicles;

    public VehicleRentalSystem() {
        vehicles = new ArrayList<>();
    }

    public boolean addVehicle(Vehicle vehicle) {
        if (findVehicle(vehicle.getPlateNumber()) != null) {
            return false;
        }

        vehicles.add(vehicle);
        return true;
    }

    public Vehicle findVehicle(String plateNumber) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getPlateNumber().equalsIgnoreCase(plateNumber)) {
                return vehicle;
            }
        }

        return null;
    }

    public void viewAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("\nNo vehicles have been added.");
            return;
        }

        System.out.println();
        System.out.println(
                "------------------------------------------------------------------------------------------------"
        );

        System.out.printf(
                "%-14s %-15s %-22s %-15s %-13s %-15s%n",
                "Type",
                "Plate Number",
                "Model",
                "Rate per Day",
                "Status",
                "Details"
        );

        System.out.println(
                "------------------------------------------------------------------------------------------------"
        );

        for (Vehicle vehicle : vehicles) {
            System.out.printf(
                    "%-14s %-15s %-22s Php %-11.2f %-13s %-15s%n",
                    vehicle.getVehicleType(),
                    vehicle.getPlateNumber(),
                    vehicle.getModel(),
                    vehicle.getBaseRatePerDay(),
                    vehicle.getAvailabilityStatus(),
                    vehicle.getAdditionalDetail()
            );
        }

        System.out.println(
                "------------------------------------------------------------------------------------------------"
        );
    }

    public void rentVehicle(String plateNumber, int numberOfDays) {
        Vehicle vehicle = findVehicle(plateNumber);

        if (vehicle == null) {
            System.out.println("\nVehicle not found!");
        } else if (!vehicle.isAvailable()) {
            System.out.println("\nVehicle not available!");
        } else {
            double totalRentalCost =
                    vehicle.calculateRentalCost(numberOfDays);

            vehicle.rentVehicle();

            System.out.printf(
                    "%nTotal rental cost: Php %.2f%n",
                    totalRentalCost
            );

            System.out.println("Vehicle rented successfully!");
        }
    }

    public void returnVehicle(String plateNumber) {
        Vehicle vehicle = findVehicle(plateNumber);

        if (vehicle == null) {
            System.out.println("\nVehicle not found!");
        } else if (vehicle.isAvailable()) {
            System.out.println("\nVehicle was not rented.");
        } else {
            vehicle.returnVehicle();
            System.out.println("\nVehicle returned successfully!");
        }
    }
}

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final VehicleRentalSystem rentalSystem =
            new VehicleRentalSystem();

    public static void main(String[] args) {
        boolean programRunning = true;

        System.out.println("==========================================");
        System.out.println("         VEHICLE RENTAL SYSTEM");
        System.out.println("==========================================");

        while (programRunning) {
            displayMenu();

            int menuChoice = readIntegerInRange(
                    "Enter your choice: ",
                    1,
                    5
            );

            switch (menuChoice) {
                case 1:
                    addVehicle();
                    break;

                case 2:
                    rentalSystem.viewAllVehicles();
                    break;

                case 3:
                    rentVehicle();
                    break;

                case 4:
                    returnVehicle();
                    break;

                case 5:
                    programRunning = false;
                    System.out.println("\nThank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid menu choice.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n========== MENU OPERATIONS ==========");
        System.out.println("1. Add Vehicle");
        System.out.println("2. View All Vehicles");
        System.out.println("3. Rent a Vehicle");
        System.out.println("4. Return a Vehicle");
        System.out.println("5. Exit");
        System.out.println("=====================================");
    }

    private static void addVehicle() {
        System.out.println("\n========== ADD VEHICLE ==========");
        System.out.println("1. Car");
        System.out.println("2. Motorcycle");
        System.out.println("3. Van");

        int vehicleType = readIntegerInRange(
                "Select vehicle type: ",
                1,
                3
        );

        String plateNumber = readUniquePlateNumber();
        String model = readNonEmptyString("Enter model: ");
        double baseRate = readPositiveDouble(
                "Enter base rate per day: Php "
        );

        Vehicle vehicle;

        if (vehicleType == 1) {
            int numberOfSeats = readPositiveInteger(
                    "Enter number of seats: "
            );

            vehicle = new Car(
                    plateNumber,
                    model,
                    baseRate,
                    numberOfSeats
            );
        } else if (vehicleType == 2) {
            int engineDisplacement = readPositiveInteger(
                    "Enter engine displacement in cc: "
            );

            vehicle = new Motorcycle(
                    plateNumber,
                    model,
                    baseRate,
                    engineDisplacement
            );
        } else {
            int cargoCapacity = readPositiveInteger(
                    "Enter cargo capacity in kg: "
            );

            vehicle = new Van(
                    plateNumber,
                    model,
                    baseRate,
                    cargoCapacity
            );
        }

        boolean successfullyAdded = rentalSystem.addVehicle(vehicle);

        if (successfullyAdded) {
            System.out.println("\nVehicle added successfully!");
        } else {
            System.out.println("\nDuplicate plate number!");
        }
    }

    private static void rentVehicle() {
        System.out.println("\n========== RENT VEHICLE ==========");

        String plateNumber = readPlateNumber(
                "Enter plate number: "
        );

        Vehicle vehicle = rentalSystem.findVehicle(plateNumber);

        if (vehicle == null) {
            System.out.println("\nVehicle not found!");
            return;
        }

        if (!vehicle.isAvailable()) {
            System.out.println("\nVehicle not available!");
            return;
        }

        int rentalDays = readPositiveInteger(
                "Enter number of rental days: "
        );

        rentalSystem.rentVehicle(plateNumber, rentalDays);
    }

    private static void returnVehicle() {
        System.out.println("\n========== RETURN VEHICLE ==========");

        String plateNumber = readPlateNumber(
                "Enter plate number: "
        );

        rentalSystem.returnVehicle(plateNumber);
    }

    private static String readUniquePlateNumber() {
        String plateNumber = "";
        boolean validPlateNumber = false;

        while (!validPlateNumber) {
            plateNumber = readPlateNumber("Enter plate number: ");

            if (rentalSystem.findVehicle(plateNumber) != null) {
                System.out.println(
                        "Duplicate plate number! Please enter another plate number."
                );
            } else {
                validPlateNumber = true;
            }
        }

        return plateNumber;
    }

    private static String readPlateNumber(String message) {
        String plateNumber = "";
        boolean validInput = false;

        while (!validInput) {
            System.out.print(message);
            plateNumber = scanner.nextLine().trim();

            if (plateNumber.matches("[A-Za-z0-9]+")) {
                validInput = true;
            } else {
                System.out.println(
                        "Invalid plate number. Use letters and numbers only."
                );
            }
        }

        return plateNumber.toUpperCase();
    }

    private static String readNonEmptyString(String message) {
        String input = "";
        boolean validInput = false;

        while (!validInput) {
            System.out.print(message);
            input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                validInput = true;
            } else {
                System.out.println("Input cannot be empty.");
            }
        }

        return input;
    }

    private static int readPositiveInteger(String message) {
        int number = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                number = Integer.parseInt(input);

                if (number > 0) {
                    validInput = true;
                } else {
                    System.out.println(
                            "Value must be greater than zero."
                    );
                }
            } catch (NumberFormatException exception) {
                System.out.println(
                        "Invalid input. Please enter a whole number."
                );
            }
        }

        return number;
    }

    private static double readPositiveDouble(String message) {
        double number = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                number = Double.parseDouble(input);

                if (number > 0) {
                    validInput = true;
                } else {
                    System.out.println(
                            "Value must be greater than zero."
                    );
                }
            } catch (NumberFormatException exception) {
                System.out.println(
                        "Invalid input. Please enter a valid decimal number."
                );
            }
        }

        return number;
    }

    private static int readIntegerInRange(
            String message,
            int minimum,
            int maximum
    ) {
        int number = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                number = Integer.parseInt(input);

                if (number >= minimum && number <= maximum) {
                    validInput = true;
                } else {
                    System.out.printf(
                            "Please enter a number from %d to %d.%n",
                            minimum,
                            maximum
                    );
                }
            } catch (NumberFormatException exception) {
                System.out.println(
                        "Invalid input. Please enter a whole number."
                );
            }
        }

        return number;
    }
}
