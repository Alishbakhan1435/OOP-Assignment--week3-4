public class Main {

    public static void main(String[] args) {

        

        // Null Constructor
        RationalNumber r1 = new RationalNumber();

        // Parameterized Constructor
        RationalNumber r2 = new RationalNumber(2, 3);

        // Copy Constructor
        RationalNumber copy = new RationalNumber(r2);

        // Third Rational Number
        RationalNumber r3 = new RationalNumber(1, 4);

                    // DISPLAY RATIONAL NUMBERS
       

        System.out.println("First Rational Number: " + r1);
        System.out.println("Second Rational Number: " + r2);
        System.out.println("Copied Rational Number: " + copy);
        System.out.println("Third Rational Number: " + r3);


    
                        // SETTERS
        

        r1.setNumerator(5);
        r1.setDenominator(6);

        System.out.println();
        System.out.println("After changing values using Setters:");
        System.out.println("First Rational Number: " + r1);

                        // GETTERS
    

        System.out.println();
        System.out.println("Values using Getters:");
        System.out.println("Numerator: " + r1.getNumerator());
        System.out.println("Denominator: " + r1.getDenominator());


                        // OPERATIONS
       

        RationalNumber sum = r2.add(r3);
        RationalNumber sub = r2.sub(r3);
        RationalNumber mul = r2.multiply(r3);
        RationalNumber div = r2.divide(r3);
                        // RESULTS
  

        System.out.println();
        System.out.println("Results of Operations:");
        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " + mul);
        System.out.println("Division: " + div);
    }
}