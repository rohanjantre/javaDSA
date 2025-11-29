interface vehicle {
    void start();

    void stop();
}

class Car implements vehicle {
    public void start() {
        System.out.println("Start Car");
    }

    public void stop() {
        System.out.println("Stop car");
    }
}

class Bike implements vehicle {
    public void start() {
        System.out.println("Start bike");
    }

    public void stop() {
        System.out.println("Stop Bike");
    }
}

public class Interface {
    public static void main(String[] args) {
        vehicle v1 = new Car();
        vehicle v2 = new Bike();
        v1.start();
        v1.stop();
        v2.start();
        v2.stop();
    }
}