interface Greeting {
    void sayHello();
}

public class Java8FeaturesDemo {
    public static void main(String[] args) {

        // Before Java 8 (Anonymous class)
        Greeting g1 = new Greeting() {
            public void sayHello() {
                System.out.println("Hello World");
            }
        };
        g1.sayHello();

        // Java 8 Lambda
        Greeting g2 = () -> System.out.println("Hello using Lambda");
        g2.sayHello();
    }
}
