public class Main {

    public static void main(String[] args) {
        // Null constructor
        Triangle t1 = new Triangle();

        // Parameterized constructor
        Triangle t2 = new Triangle(3.0, 4.0, 5.0);

        
        // Copy constructor
        Triangle copy = new Triangle(t2);

        // toString() se print
        System.out.println("Triangle 1: " + t1);
        System.out.println("Triangle 2: " + t2);
        System.out.println("Triangle 3: " + copy);
    }
}