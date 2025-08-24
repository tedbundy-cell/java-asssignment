class Transport {
    private double distance;

    public Transport(double distance) throws Exception {
        if (distance <= 0) throw new Exception("Invalid distance!");
        this.distance = distance;
    }

    public double getDistance() { return distance; }

    public double calculateFare() { return 0; } // overridden
}

class Bus extends Transport {
    public Bus(double distance) throws Exception { super(distance); }

    @Override
    public double calculateFare() { return getDistance() * 2; }
}

class Train extends Transport {
    public Train(double distance) throws Exception { super(distance); }

    @Override
    public double calculateFare() { return getDistance() * 1.5; }
}

class Taxi extends Transport {
    public Taxi(double distance) throws Exception { super(distance); }

    @Override
    public double calculateFare() { return 50 + getDistance() * 5; }
}
