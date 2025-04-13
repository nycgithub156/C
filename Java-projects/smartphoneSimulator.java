import java.util.Scanner;

class smartphoneClass {
    
    private String tradeMark;
    private String model;
    private int storageGB;
    private double storageUsedGB;
    private int battery;
    private boolean isOn;

    public smartphoneClass(String tradeMark, String model, int storageGB) {
        this.tradeMark = tradeMark;
        this.model = model;
        this.storageGB = storageGB;
        this.storageUsedGB = 0.0;
        this.battery = 100;
        this.isOn = false; 
    }

    public void turnOn() {
        if (battery > 0) {
            isOn = true;
            System.out.println("The phone is now ON!");
        } else {
            System.out.println("Battery is empty!!!");
        }
    }

    public void turnOff() {
        if (!isOn) {
            System.out.println("Phone is already off.");
            return;
        }
        
        if (battery <= 5) {
            System.out.println("Warning: Critical battery! Turning off to save power.");
        }
        
        isOn = false;
        System.out.println("Phone is now OFF.");
    }

    public void toUseStorage(double weight) {
        if (weight > (storageGB - storageUsedGB)) {
            System.out.println("There is no space enough!!!");
            return;
        } else {
            storageUsedGB += weight;
            if ((storageUsedGB/storageGB) * 100 >= 90) {
                System.out.println("Storage almost full. Free up space");
            }
        }
    }

    public void freeUpStorage(double space) {
        if ((space > storageUsedGB) || space < 0) {
            System.out.println("Invalid value!!!");
            return;
        } else {
            storageUsedGB -= space;
        }
    }

    public void chargeBattery(int percentage) {
        if ((percentage + battery) > 100 || percentage < 0) {
            System.out.println("Invalid value!!!");
            return;
        } else {
            battery += percentage;
        }
    }

    public void wasteBattery(int percentage) {
        if ((battery - percentage) < 0 || percentage < 0) {
            System.out.println("Invalid value!!!");
            return;
        } else {
            battery -= percentage;
        }
    }

    public String getTradeMark() {
        return tradeMark;
    }

    public String getModel() {
        return model;
    }

    public int getStorageGB() {
        return storageGB;
    }

    public double getStorageUsedGB() {
        return storageUsedGB;
    }

    public int getBattery() {
        return battery;
    }

    public boolean isOn() {
        return isOn;
    }

    public void showStatus() {
        System.out.println("\n--- Phone Status ---");
        System.out.println("Brand: " + tradeMark);
        System.out.println("Model: " + model);
        System.out.println("Storage: " + storageUsedGB + "GB / " + storageGB + "GB");
        System.out.println("Battery: " + battery + "%");
        System.out.println("Power Status: " + (isOn ? "ON" : "OFF"));
        System.out.println("-------------------\n");
    }
}

public class smartphoneSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        smartphoneClass phone = new smartphoneClass("Samsung", "Galaxy S23", 128);
        int choice;
    
        do {
            System.out.println("\n=== Smartphone Simulator ===");
            System.out.println("1. Power On");
            System.out.println("2. Power Off");
            System.out.println("3. Use Storage");
            System.out.println("4. Free Up Storage");
            System.out.println("5. Charge Battery");
            System.out.println("6. Use Battery");
            System.out.println("7. Check Status");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            
            switch(choice) {
                case 1:
                    phone.turnOn();
                    break;
                case 2:
                    phone.turnOff();
                    break;
                case 3:
                    System.out.print("Enter GB to use: ");
                    phone.toUseStorage(scanner.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter GB to free: ");
                    phone.freeUpStorage(scanner.nextDouble());
                    break;
                case 5:
                    System.out.print("Enter percentage to charge: ");
                    phone.chargeBattery(scanner.nextInt());
                    break;
                case 6:
                    System.out.print("Enter percentage to use: ");
                    phone.wasteBattery(scanner.nextInt());
                    break;
                case 7:
                    phone.showStatus();
                    break;
                case 0:
                    System.out.println("Exiting simulator...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 0);
        
        scanner.close();
    }
}

