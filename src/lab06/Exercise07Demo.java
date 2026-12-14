package lab06;

abstract class Transport {
    public abstract void move();

    public abstract double getSpeed();
}

class Bicycle extends Transport {
    private static final double SPEED_KMH = 20.0;

    @Override
    public void move() {
        System.out.println("Bicycle pedals along the path");
    }

    @Override
    public double getSpeed() {
        return SPEED_KMH;
    }
}

class Bus extends Transport {
    private static final double SPEED_KMH = 40.0;

    @Override
    public void move() {
        System.out.println("Bus drives the campus loop");
    }

    @Override
    public double getSpeed() {
        return SPEED_KMH;
    }
}

class Train extends Transport {
    private static final double SPEED_KMH = 120.0;

    @Override
    public void move() {
        System.out.println("Train runs the city line");
    }

    @Override
    public double getSpeed() {
        return SPEED_KMH;
    }
}

public class Exercise07Demo {
    public static void main(String[] args) {
        Transport[] transports = {
                new Bicycle(),
                new Bus(),
                new Train()
        };

        for (Transport transport : transports) {
            transport.move();
            System.out.println("speed: " + transport.getSpeed());
        }
    }
}