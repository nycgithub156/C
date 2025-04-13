import java.util.Scanner;

class Car {
    private String licensePlate;
    private String model;
    private int year;
    private double speed;
    private double fuelAmount;
    private double tankCapacity;

    public Car(String licensePlate, String model, int year, double tankCapacity) {
        this.licensePlate = licensePlate;
        this.model = model;
        this.year = year;
        this.speed = 0.0;
        this.tankCapacity = tankCapacity;
        this.fuelAmount = tankCapacity; 
    }

    public void accelerate(double accelerationValue) {
        if (accelerationValue <= 0) {
            System.out.println("Acceleration value must be positive");
            return;
        }

        if (fuelAmount <= 0) {
            System.out.println("Not enough fuel to accelerate");
            return;
        }

        double fuelConsumed = 0.01 * accelerationValue;
        if (fuelConsumed > fuelAmount) {
            fuelConsumed = fuelAmount;
        }

        speed += 0.1 * accelerationValue;
        fuelAmount -= fuelConsumed;

        if (speed > 150) {
            speed = 150;
            System.out.println("Maximum speed reached (150 km/h)");
        }

        System.out.printf("Accelerated to %.1f km/h. Remaining fuel: %.1f liters%n", speed, fuelAmount);
    }

    public void brake(double brakingValue) {
        if (brakingValue <= 0) {
            System.out.println("Braking value must be positive");
            return;
        }

        if (speed <= 0) {
            System.out.println("Car is already stopped");
            return;
        }

        speed -= 0.1 * brakingValue;
        if (speed < 0) {
            speed = 0;
        }

        System.out.printf("Braked to %.1f km/h%n", speed);
    }

    public void refuel(double fuelAmountToAdd) {
        if (fuelAmountToAdd <= 0) {
            System.out.println("Fuel amount must be positive");
            return;
        }

        if (fuelAmount + fuelAmountToAdd > tankCapacity) {
            fuelAmount = tankCapacity;
            System.out.printf("Tank filled to maximum capacity (%.1f liters)%n", tankCapacity);
        } else {
            fuelAmount += fuelAmountToAdd;
            System.out.printf("Added %.1f liters. Current fuel: %.1f liters%n", 
                           fuelAmountToAdd, fuelAmount);
        }
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getSpeed() {
        return speed;
    }

    public double getFuelAmount() {
        return fuelAmount;
    }

    public double getTankCapacity() {
        return tankCapacity;
    }

    public void displayInfo() {
        System.out.println("\nCar Information:");
        System.out.println("License Plate: " + licensePlate);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.printf("Speed: %.1f km/h%n", speed);
        System.out.printf("Fuel: %.1f/%.1f liters%n", fuelAmount, tankCapacity);
    }
}

public class carSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Car Simulator!\n");

        System.out.println("Enter the car's license plate:");
        String licensePlate = scanner.nextLine();
        
        System.out.println("Enter the car's model:");
        String model = scanner.nextLine();
        
        System.out.println("Enter the car's year:");
        int year = scanner.nextInt();
        
        System.out.println("Enter the car's maximum tank capacity (in liters):");
        double tankCapacity = scanner.nextDouble();

        Car myCar = new Car(licensePlate, model, year, tankCapacity);

        int option;
        
        do {
            System.out.println("\nChoose an action:");
            System.out.println("1 - Accelerate");
            System.out.println("2 - Brake");
            System.out.println("3 - Refuel");
            System.out.println("4 - Show car info");
            System.out.println("5 - Exit");
            System.out.print("Option: ");
            
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.print("How much do you want to accelerate? ");
                    double accelValue = scanner.nextDouble();
                    myCar.accelerate(accelValue);
                    break;
                case 2:
                    System.out.print("How much do you want to brake? ");
                    double brakeValue = scanner.nextDouble();
                    myCar.brake(brakeValue);
                    break;
                case 3:
                    System.out.print("How much fuel do you want to add? ");
                    double fuelValue = scanner.nextDouble();
                    myCar.refuel(fuelValue);
                    break;
                case 4:
                    myCar.displayInfo();
                    break;
                case 5:
                    System.out.println("Exiting simulator...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (option != 5);

        scanner.close();
    }
}