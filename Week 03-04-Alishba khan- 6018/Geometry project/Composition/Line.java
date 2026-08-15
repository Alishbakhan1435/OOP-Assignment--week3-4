public class Line {

    private Point A;
    private Point B;

    // Null Constructor
    public Line() {
        this.A = new Point();
        this.B = new Point();
    }

    // Parameterized Constructor
    public Line(Point p1, Point p2) {
        this.A = p1;
        this.B = p2;
    }

    // Copy Constructor
    public Line(Line obj) {
        this.A = obj.A;
        this.B = obj.B;
    }

    // Setters
    public void setA(Point A) {
        this.A = A;
    }

    public void setB(Point B) {
        this.B = B;
    }

    // Getters
    public Point getA() {
        return A;
    }

    public Point getB() {
        return B;
    }

    // Intersection of two lines
    public Point intersection(Line L2) {

        double x1 = A.getX();
        double y1 = A.getY();

        double x2 = B.getX();
        double y2 = B.getY();

        double x3 = L2.A.getX();
        double y3 = L2.A.getY();

        double x4 = L2.B.getX();
        double y4 = L2.B.getY();

        double denominator =
                (x1 - x2) * (y3 - y4)
                - (y1 - y2) * (x3 - x4);

        // Parallel lines
        if (denominator == 0) {
            return null;
        }

        double x =
                ((x1 * y2 - y1 * x2) * (x3 - x4)
                - (x1 - x2) * (x3 * y4 - y3 * x4))
                / denominator;

        double y =
                ((x1 * y2 - y1 * x2) * (y3 - y4)
                - (y1 - y2) * (x3 * y4 - y3 * x4))
                / denominator;

        return new Point(x, y);
    }

    // Show Method
    public void show() {
        System.out.println("A = " + A);
        System.out.println("B = " + B);
    }

    // toString Method
    @Override
    public String toString() {
        return "Line{A=" + A + ", B=" + B + "}";
    }
}