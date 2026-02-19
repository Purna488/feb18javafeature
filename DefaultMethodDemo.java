interface Vehicle {
    default void start() {
        System.out.println("Vehicle Starting...");
    }
}

class Car implements Vehicle {
}

public class DefaultMethodDemo {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}
