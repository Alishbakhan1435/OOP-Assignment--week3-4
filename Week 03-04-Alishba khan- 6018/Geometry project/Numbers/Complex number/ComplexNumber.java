public class ComplexNumber {

    private double real;
    private double imaginary;

    // Null Constructor
    public ComplexNumber() {
        this.real = 0;
        this.imaginary = 0;
    }

    // Parameterized Constructor
    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Copy Constructor
    public ComplexNumber(ComplexNumber obj) {
        this.real = obj.real;
        this.imaginary = obj.imaginary;
    }

    // Getters

public double getReal() {
    return real;
}

public double getImaginary() {
    return imaginary;
}


// Setters

public void setReal(double real) {
    this.real = real;
}

public void setImaginary(double imaginary) {
    this.imaginary = imaginary;
}

    // Add two Complex Numbers
public ComplexNumber add(ComplexNumber obj) {

    double realPart = this.real + obj.real;
    double imagPart = this.imaginary + obj.imaginary;

    ComplexNumber result = new ComplexNumber(realPart, imagPart);

    return result;
}
    // sub two Complex Numbers
public ComplexNumber sub(ComplexNumber obj) {

    double realPart = this.real - obj.real;
    double imagPart = this.imaginary - obj.imaginary;

    ComplexNumber result = new ComplexNumber(realPart, imagPart);

    return result;
}
   // Multiply two Complex Numbers
public ComplexNumber multiply(ComplexNumber obj) {

    double realPart = (this.real * obj.real)-(this.imaginary * obj.imaginary);

    double imagPart = (this.real * obj.imaginary)+(this.imaginary * obj.real);

    ComplexNumber result = new ComplexNumber(realPart, imagPart);

    return result;
}
    // toString
    @Override
    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        } else {
            return real + " - " + (-imaginary) + "i";
        }
    }
}