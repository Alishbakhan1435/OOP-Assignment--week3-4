public class TrianglePoint {

    private Point A;
    private Point B;
    private Point C;

    // NULL Constructor
    public TrianglePoint() {
        this.A = new Point();
        this.B = new Point();
        this.C = new Point();
    }

    // Parameterized Constructor
    public TrianglePoint(Point A, Point B, Point C) {
        this.A = A;
        this.B = B;
        this.C = C;
    }

    // Copy Constructor
    public TrianglePoint(TrianglePoint obj) {
        this.A = obj.A;
        this.B = obj.B;
        this.C = obj.C;
    }

    // Setters
    public void setA(Point A) {
        this.A = A;
    }

    public void setB(Point B) {
        this.B = B;
    }

    public void setC(Point C) {
        this.C = C;
    }

    // Getters
    public Point getA() {
        return A;
    }

    public Point getB() {
        return B;
    }

    public Point getC() {
        return C;
    }

    // Show
    public void show() {
        System.out.println("A = " + A);
        System.out.println("B = " + B);
        System.out.println("C = " + C);
    }
@Override
public String toString() {
    return "A = " + A + "\n" +
           "B = " + B + "\n" +
           "C = " + C;}
}