
class Scooter extends Vehicle {
    private final int rangeKm;

    public Scooter(int id, int location, int rangeKm) {
        super(id, location);
        this.rangeKm = rangeKm;
    }

    public int getRangeKm() { return rangeKm; }

    @Override public String getType() { return "Scooter"; }
    @Override public String toString() {
        return String.format("Scooter[id=%d, loc=%d, range=%dkm, busy=%s]",
                getId(), getLocation(), rangeKm, isBusy());
    }
}
