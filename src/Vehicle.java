
abstract class Vehicle {
    private final int id;
    private int location; 
    private boolean busy = false;

    protected Vehicle(int id, int location) {
        this.id = id;
        this.location = location;
    }

    public int getId() { return id; }
    public int getLocation() { return location; }
    public void setLocation(int location) { this.location = location; }

    public boolean isBusy() { return busy; }
    public void setBusy(boolean busy) { this.busy = busy; }

    public abstract String getType();
}




