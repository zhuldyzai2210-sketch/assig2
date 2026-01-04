import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> printAllVehicles();
                    case 2 -> addNewCar();
                    case 3 -> addNewBus();
                    case 4 -> showTotalInsuranceFees();
                    case 5 -> showVehiclesOlderThanN();
                    case 6 -> performServiceForAll();
                    case 7 -> running = false;
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                scanner.nextLine();
            }
            System.out.println();
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("1. Print all vehicles");
        System.out.println("2. Add new car");
        System.out.println("3. Add new bus");
        System.out.println("4. Show total insurance fees");
        System.out.println("5. Show vehicles older than N years");
        System.out.println("6. Perform service for all");
        System.out.println("7. Quit");
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles");
            return;
        }
        vehicles.forEach(System.out::println);
    }

    private void addNewCar() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Doors: ");
        int doors = scanner.nextInt();
        scanner.nextLine();

        vehicles.add(new Car(model, year, price, doors));
        System.out.println("Car added");
    }

    private void addNewBus() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Capacity: ");
        int cap = scanner.nextInt();
        scanner.nextLine();

        vehicles.add(new Bus(model, year, price, cap));
        System.out.println("Bus added");
    }

    private void showTotalInsuranceFees() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.println("Total insurance: " + total);
    }

    private void showVehiclesOlderThanN() {
        System.out.print("Current year: ");
        int year = scanner.nextInt();
        System.out.print("N: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (Vehicle v : vehicles) {
            if (v.getAge(year) > n) {
                System.out.println(v);
            }
        }
    }

    private void performServiceForAll() {
        for (Vehicle v : vehicles) {
            ((Servicable) v).performService();
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}

