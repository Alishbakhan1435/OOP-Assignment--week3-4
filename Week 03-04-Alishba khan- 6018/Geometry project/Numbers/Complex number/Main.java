public class Main {

    public static void main(String[] args) {

        // Null Constructor
        ComplexNumber c1 = new ComplexNumber();

        // Parameterized Constructor
        ComplexNumber c2 = new ComplexNumber(5, 3);

        // Copy Constructor
        ComplexNumber copy = new ComplexNumber(c2);

        // Add
        ComplexNumber sum = c2.add(copy);

        // Subtract
        ComplexNumber sub = c2.sub(copy);

        // Multiply
        ComplexNumber mul = c2.multiply(copy);

        // Getters
        System.out.println("Real Part: " + c2.getReal());
        System.out.println("Imaginary Part: " + c2.getImaginary());

        // Setters
        c1.setReal(10);
        c1.setImaginary(4);

        // Print
        System.out.println("Complex Number 1: " + c1);
        System.out.println("Complex Number 2: " + c2);
        System.out.println("Copy: " + copy);
        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " + mul);
    }
}