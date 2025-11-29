
class ScooterOption {
    private final Scooter scooter;
    private final int tripDistance;
    private final boolean canCompleteFullTrip;
    private final boolean meets50Percent;
    private final int distanceToClient;

    public ScooterOption(Scooter scooter, int tripDistance, boolean canCompleteFullTrip, boolean meets50Percent, int distanceToClient) {
        this.scooter = scooter;
        this.tripDistance = tripDistance;
        this.canCompleteFullTrip = canCompleteFullTrip;
        this.meets50Percent = meets50Percent;
        this.distanceToClient = distanceToClient;
    }

    public Scooter getScooter() { return scooter; }
    public int getTripDistance() { return tripDistance; }
    public boolean canCompleteFullTrip() { return canCompleteFullTrip; }
    public boolean isMeets50Percent() { return meets50Percent; }
    public int getDistanceToClient() { return distanceToClient; }

    public String toStringSummary() {
        String suff = canCompleteFullTrip ? "can complete full trip" :
                String.format("CAN'T complete full trip, max %.1f%% of trip",
                        (scooter.getRangeKm() * 100.0 / tripDistance));
        return String.format("%s (id=%d) - loc=%d, range=%dkm, distToClient=%d -> %s",
                scooter.getType(), scooter.getId(), scooter.getLocation(), scooter.getRangeKm(), distanceToClient, suff);
    }
}
