import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class BoltMediator implements IMediator {
    private static BoltMediator instance;

    private final Map<Integer, Vehicle> vehicles = new HashMap<>();

    private BoltMediator() {}

    public static synchronized BoltMediator getInstance() {
        if (instance == null) instance = new BoltMediator();
        return instance;
    }

    @Override
    public void registerVehicle(Vehicle v) {
        vehicles.put(v.getId(), v);
    }

    @Override
    public Vehicle getVehicleById(int id) {
        return vehicles.get(id);
    }

    @Override
    public List<Car> requestClosestCars(int clientLocation, int count) {
        return vehicles.values().stream()
                .filter(v -> v instanceof Car)
                .map(v -> (Car) v)
                .filter(car -> !car.isBusy())
                .sorted(Comparator.comparingInt(car -> Math.abs(car.getLocation() - clientLocation)))
                .limit(count)
                .collect(Collectors.toList());
    }

    public List<ScooterOption> requestScooters(int clientLocation, int destinationLocation) {
        int tripDistance = Math.abs(destinationLocation - clientLocation);
        List<ScooterOption> options = vehicles.values().stream()
                .filter(v -> v instanceof Scooter)
                .map(v -> (Scooter) v)
                .filter(s -> !s.isBusy())
                .map(scooter -> {
                    boolean canCompleteFull = scooter.getRangeKm() >= tripDistance;
                    boolean meets50Percent = scooter.getRangeKm() >= Math.ceil(tripDistance * 0.5);
                    int distanceToClient = Math.abs(scooter.getLocation() - clientLocation);
                    return new ScooterOption(scooter, tripDistance, canCompleteFull, meets50Percent, distanceToClient);
                })
                .filter(opt -> opt.isMeets50Percent()) // filter out scooters that cannot do >=50% of trip
                .sorted(Comparator.comparingInt(ScooterOption::getDistanceToClient)) // sort by proximity
                .collect(Collectors.toList());

        return options;
    }

    @Override
    public synchronized boolean assignVehicleToClient(int vehicleId, int clientId) {
        Vehicle v = vehicles.get(vehicleId);
        if (v == null) return false;
        if (v.isBusy()) return false;
        v.setBusy(true);
        System.out.println("Vehicle " + v.getId() + " assigned to client " + clientId);
        return true;
    }
}
