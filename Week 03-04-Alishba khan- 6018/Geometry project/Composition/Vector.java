public class Vector {

    private double x;
    private double y;

    // Null Constructor
    public Vector() {
        this.x = 0;
        this.y = 0;
    }

    // Parameterized Constructor
    public Vector(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Copy Constructor
    public Vector(Vector obj) {
        this.x = obj.x;
        this.y = obj.y;
    }

    // Setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Magnitude
    public double magnitude() {
    double result = Math.sqrt((x * x) + (y * y));
    return result;
}
   // Direction .....
   // Direction = tan⁻¹(y / x)
    public double direction() {
    double result = Math.atan2(y, x);
    return result;
}

    // Dot Product....
    // A · B = (Ax × Bx) + (Ay × By)
   public double dotProduct(Vector obj) {
    double result = (this.x * obj.x) + (this.y * obj.y);
    return result;
}
// cross product
// A × B = (Ax × By) − (Ay × Bx)
    public double crossProduct(Vector obj) {
    double result = (this.x * obj.y) - (this.y * obj.x);
    return result;
}
 
    // Projection
    // Projection = (Dot Product / Magnitude²) × Second Vector
public Vector projection(Vector obj) {

    double dotProduct = this.dotProduct(obj);

    double magnitudeSquared = (obj.x * obj.x) + (obj.y * obj.y);

    double scalar = dotProduct / magnitudeSquared;

    double resultX = scalar * obj.x;
    double resultY = scalar * obj.y;

    Vector result = new Vector(resultX, resultY);

    return result;
}
    // Show Method
    public void show() {
        System.out.println("X: " + x);
        System.out.println("Y: " + y);
    }  
    // toString
@Override
  
    public String toString() {
        return "Vector{" +  "x=" + x +", y=" + y +'}';
    }}
