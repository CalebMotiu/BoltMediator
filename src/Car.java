
class Car extends Vehicle {
    public Car(int id, int location) { super(id, location); }
    @Override public String getType() { return "Car"; }
    @Override public String toString() {
        return String.format("Car[id=%d, loc=%d, busy=%s]", getId(), getLocation(), isBusy());
    }
}
