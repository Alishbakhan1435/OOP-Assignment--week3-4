public class Point {

    private double x;
    private double y;

    // NULL Constructor
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // Parameterized Constructor
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Copy Constructor
    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    // Add two points
    public Point add(Point p) {
        return new Point(this.x + p.x, this.y + p.y);
    }

    // Subtract two points
    public Vector subtract(Point p) {
        return new Vector(this.x - p.x, this.y - p.y);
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

    // Show Method
    public void show() {
        System.out.println("X: " + x);
        System.out.println("Y: " + y);
    }
     // toString Method
    @Override
public String toString() {
    return "X = " + x + ", Y = " + y;
}}