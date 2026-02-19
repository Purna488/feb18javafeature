import java.util.*;

public class MethodReferenceDemo {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Ravi", "Kiran", "Anil");

        // Lambda
        names.forEach(name -> System.out.println(name));

        // Method Reference
        names.forEach(System.out::println);
    }
}

