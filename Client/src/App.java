
import java.util.Scanner;

public class App {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        while (true) {
            showMenu();
            int choice = readPositiveInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    createCar();
                    break;
                case 2:
                    addFuel();
                    break;
                case 3:
                    fuelStats();
                    break;
                case 0:
                    exit();
                    break;
                default:
                    System.out.println("Invalid choice! Please select a valid option.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Welcome to Car Management CLI! ===");
        System.out.println("1 -> Create Car");
        System.out.println("2 -> Add Fuel");
        System.out.println("3 -> View Fuel Stats");
        System.out.println("0 -> Exit");
    }

    private static void createCar() {
        System.out.println("\n--- Create a Car ---");

        String brand;
        do {
            System.out.print("Brand: ");
            brand = scanner.nextLine().trim();
            if (brand.isEmpty()) System.out.println("Brand cannot be empty!");
        } while (brand.isEmpty());

        String model;
        do {
            System.out.print("Model: ");
            model = scanner.nextLine().trim();
            if (model.isEmpty()) System.out.println("Model cannot be empty!");
        } while (model.isEmpty());

        int year = 0;
        boolean validYear = false;
        do {
            try {
                System.out.print("Year: ");
                year = Integer.parseInt(scanner.nextLine());
                if (year > 1885 && year <= 2100) validYear = true;
                else System.out.println("Enter a valid year between 1886 and 2100!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number for the year.");
            }
        } while (!validYear);

        System.out.println("✅ Car created: " + brand + " " + model + " (" + year + ")");
        // TODO: Call API to send this car to backend
    }

    private static void addFuel() {
        System.out.println("\n--- Add Fuel ---");

        int carId = readPositiveInt("Car ID: ");
        double liters = readPositiveDouble("Liters: ");
        double price = readPositiveDouble("Price: ");
        double odo = readPositiveDouble("Odometer: ");

        System.out.println("✅ Fuel entry added for Car ID: " + carId);
        // TODO: Call API to send fuel entry to backend
    }

    private static void fuelStats() {
        System.out.println("\n--- Fuel Stats ---");
        int carId = readPositiveInt("Car ID: ");
        System.out.println("Fetching fuel stats for Car ID: " + carId);
        // TODO: Call API to fetch stats from backend
    }

    private static int readPositiveInt(String message) {
        int value = -1;
        do {
            try {
                System.out.print(message);
                value = Integer.parseInt(scanner.nextLine());
                if (value <= 0) System.out.println("Enter a positive number!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        } while (value <= 0);
        return value;
    }

    private static double readPositiveDouble(String message) {
        double value = -1;
        do {
            try {
                System.out.print(message);
                value = Double.parseDouble(scanner.nextLine());
                if (value <= 0) System.out.println("Enter a positive number!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        } while (value <= 0);
        return value;
    }

    private static void exit() {
        System.out.print("Are you sure you want to exit? (yes/no): ");
        String choice = scanner.nextLine().trim();
        if (choice.equalsIgnoreCase("yes")) {
            System.out.println("Goodbye!");
            System.exit(0);
        }
    }
}
