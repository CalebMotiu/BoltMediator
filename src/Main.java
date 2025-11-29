
public class Main {
    public static void main(String[] args) {
        BoltMediator mediator = BoltMediator.getInstance();

        mediator.registerVehicle(new Car(1, 10));
        mediator.registerVehicle(new Car(2, 15));
        mediator.registerVehicle(new Car(3, 40));
        mediator.registerVehicle(new Car(4, 12));
        mediator.registerVehicle(new Car(5, 85));

        mediator.getVehicleById(2).setBusy(true);

        mediator.registerVehicle(new Scooter(101, 11, 5));   
        mediator.registerVehicle(new Scooter(102, 13, 3));   
        mediator.registerVehicle(new Scooter(103, 50, 20));  
        mediator.registerVehicle(new Scooter(104, 9, 2));    
        
        mediator.getVehicleById(104).setBusy(true);

        Client client = new Client(1001, 14, mediator);

        client.requestCarOptions();

        client.requestScooterOptions(17);


        client.chooseVehicle(1);

        client.chooseVehicle(2);

        client.requestScooterOptions(40); 

        client.chooseVehicle(103);
    }
}