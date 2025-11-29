import java.util.List;

class Client {
    private final int id;
    private final int location;
    private final IMediator mediator;

    public Client(int id, int location, IMediator mediator) {
        this.id = id;
        this.location = location;
        this.mediator = mediator;
    }

    public int getId() { return id; }
    public int getLocation() { return location; }

    public void requestCarOptions() {
        List<Car> options = mediator.requestClosestCars(location, 3);
        System.out.println("=== Car options for client at " + location + " ===");
        if (options.isEmpty()) System.out.println("(no available cars)");
        for (Car c : options) {
            int dist = Math.abs(c.getLocation() - location);
            System.out.println(String.format("Car id=%d at %d (distance=%d)", c.getId(), c.getLocation(), dist));
        }
    }

    public void requestScooterOptions(int destinationLocation) {
        int tripDistance = Math.abs(destinationLocation - location);
        System.out.println("=== Scooter options for trip from " + location + " to " + destinationLocation + " (distance=" + tripDistance + ") ===");
        List<ScooterOption> options = mediator.requestScooters(location, destinationLocation);
        if (options.isEmpty()) {
            System.out.println("(no valid scooters: none meets 50% of trip requirement)");
            return;
        }
        for (ScooterOption so : options) {
            System.out.println(so.toStringSummary());
        }
    }

    public void chooseVehicle(int vehicleId) {
        Vehicle v = mediator.getVehicleById(vehicleId);
        if (v == null) {
            System.out.println("No vehicle with id " + vehicleId);
            return;
        }
        boolean success = mediator.assignVehicleToClient(vehicleId, id);
        if (success) {
            System.out.println("Client " + id + " assigned vehicle " + vehicleId + " (" + v.getType() + ")");
        } else {
            System.out.println("Vehicle " + vehicleId + " could not be assigned (maybe busy).");
        }
    }
}