public class RationalNumber {

    private int numerator;
    private int denominator;

    // Null Constructor
    public RationalNumber() {
        this.numerator = 0;
        this.denominator = 1;
    }

    // Parameterized Constructor
    public RationalNumber(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    // Copy Constructor
    public RationalNumber(RationalNumber obj) {
        this.numerator = obj.numerator;
        this.denominator = obj.denominator;
    }

    // Getters
    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    // Setters
    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    // Add two Rational Numbers
    public RationalNumber add(RationalNumber obj) {

        int num = (this.numerator * obj.denominator)
                + (obj.numerator * this.denominator);

        int den = this.denominator * obj.denominator;

        RationalNumber result = new RationalNumber(num, den);

        return result;
    }

    // Subtract two Rational Numbers
    public RationalNumber sub(RationalNumber obj) {

        int num = (this.numerator * obj.denominator)
                - (obj.numerator * this.denominator);

        int den = this.denominator * obj.denominator;

        RationalNumber result = new RationalNumber(num, den);

        return result;
    }

    // Multiply two Rational Numbers
    public RationalNumber multiply(RationalNumber obj) {

        int num = this.numerator * obj.numerator;
        int den = this.denominator * obj.denominator;

        RationalNumber result = new RationalNumber(num, den);

        return result;
    }

    // Divide two Rational Numbers
    public RationalNumber divide(RationalNumber obj) {

        int num = this.numerator * obj.denominator;
        int den = this.denominator * obj.numerator;

        RationalNumber result = new RationalNumber(num, den);

        return result;
    }

    // toString
    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
    

