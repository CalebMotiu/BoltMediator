import java.util.List;

interface IMediator {
    void registerVehicle(Vehicle v);
    List<Car> requestClosestCars(int clientLocation, int count);
    List<ScooterOption> requestScooters(int clientLocation, int destinationLocation);
    boolean assignVehicleToClient(int vehicleId, int clientId); // returns true if success
    Vehicle getVehicleById(int id);
}
