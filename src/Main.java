public class Main {
    public static void main(String[] args) {

        Vehicle car1 = new Vehicle("Toyota Camry", "Sedan", 45.0);
        Vehicle car2 = new Vehicle("BMW X5", "SUV", 90.0);
        Vehicle car3 = new Vehicle("Ford Transit", "Van", 70.0);

        Client client1 = new Client("Alice", 28, true);
        Client client2 = new Client("Bob", 19, false);

        RentalService service = new RentalService("SuperRent", "Berlin");

        System.out.println("=== VEHICLES ===");
        car1.printInfo();
        car2.printInfo();
        car3.printInfo();

        System.out.println("\n=== CLIENTS ===");
        client1.printInfo();
        client2.printInfo();

        System.out.println("\n=== RENTAL SERVICE ===");
        service.printInfo();

        System.out.println("\n=== VEHICLE PRICE COMPARISON ===");
        if (car1.comparePrice(car2) < 0) {
            System.out.println(car1.getModel() + " is cheaper than " + car2.getModel());
        } else {
            System.out.println(car2.getModel() + " is cheaper or equal in price to " + car1.getModel());
        }

        System.out.println("\n=== LICENSE CHECK ===");
        if (client2.isHasLicense()) {
            System.out.println(client2.getName() + " can rent a vehicle.");
        } else {
            System.out.println(client2.getName() + " cannot rent a vehicle (no license).");
        }

        System.out.println("\n=== LOOP THROUGH VEHICLES ===");
        Vehicle[] fleet = { car1, car2, car3 };

        double maxPrice = 0;

        for (int i = 0; i < fleet.length; i++) {
            System.out.println("Vehicle " + (i + 1) + ": " + fleet[i].getModel() +
                    ", price: " + fleet[i].getDailyPrice() + "$");

            if (fleet[i].getDailyPrice() > maxPrice) {
                maxPrice = fleet[i].getDailyPrice();
            }
        }

        System.out.println("Most expensive vehicle price: " + maxPrice + "$");

        System.out.println("\n=== RENTAL COST CALCULATION ===");
        double cost = service.calculateRentalCost(car2, 5);
        System.out.println("Renting " + car2.getModel() + " for 5 days costs: " + cost + "$");
    }
}
