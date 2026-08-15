public class Main {

    public static void main(String[] args) {

   
                        // POINT
  

        // NULL Constructor
        Point p1 = new Point();

        // Parameterized Constructor
        Point p2 = new Point(5, 7);

        // Copy Constructor
        Point copy = new Point(p2);

        // Add two points
        Point sum = p2.add(copy);

        // Subtract two points
        Vector subtraction = p2.subtract(copy);

         // Print Points
System.out.println("--Print Points--");
System.out.println("Null Constructor: " + p1);
System.out.println("Parameterized Constructor: " + p2);
System.out.println("Copy Constructor: " + copy);

// Add
System.out.println("Point 2 + Point 3: " + sum);

// Subtract
System.out.println("Point 2 - Point 3: " + subtraction);
       
                            // VECTOR
      

        // Vector for testing
        Vector v1 = new Vector(3, 4);
        Vector v2 = new Vector(2, 1);

        // Magnitude
        double magnitude = v1.magnitude();

        // Direction
        double direction = v1.direction();

        // Dot Product
        double dot = v1.dotProduct(v2);

        // Cross Product
        double cross = v1.crossProduct(v2);

        // Projection
        Vector projection = v1.projection(v2);
        // Print Vector Functions
        System.out.println("--Print Vector--");
        System.out.println("Vector 1: " + v1);
        System.out.println("Vector 2: " + v2);
        System.out.println("Magnitude: " + magnitude);
        System.out.println("Direction: " + direction);
        System.out.println("Dot Product: " + dot);
        System.out.println("Cross Product: " + cross);
        System.out.println("Projection: " + projection);

       
        
                        // LINE
      

        // Points of first line
        Point A1 = new Point(0, 0);
        Point B1 = new Point(4, 4);

        // Points of second line
        Point A2 = new Point(0, 4);
        Point B2 = new Point(4, 0);

        // Create first line
        Line L1 = new Line(A1, B1);

        // Create second line
        Line L2 = new Line(A2, B2);

        // Find intersection point
        Point P = L1.intersection(L2);

            // Print Lines
        System.out.println("--Print Line--");
        System.out.println("Line 1: " + L1);
        System.out.println("Line 2: " + L2);

        // Print Intersection
        System.out.println("Intersection Point: " + P);


                    // TRIANGLE USING POINTS



//NULL Constructor
TrianglePoint t1 = new TrianglePoint();

// Parameterized Constructor

Point A = new Point(0, 0);
Point B = new Point(4, 0);
Point C = new Point(2, 3);
TrianglePoint t2 = new TrianglePoint(A, B, C);


// Copy Constructor
TrianglePoint t3 = new TrianglePoint(t2);


// Setters
t2.setA(new Point(1, 1));
t2.setB(new Point(5, 1));
t2.setC(new Point(3, 4));

// Getters
System.out.println("A: " + t2.getA());
System.out.println("B: " + t2.getB());
System.out.println("C: " + t2.getC());


// toString
System.out.println("--Print TRIANGLE COMPOSED BY POINT--");
System.out.println("Null Constructor: " + t1);
System.out.println("Parameterized Constructor: " + t2);
System.out.println("Copy Constructor: " + t3);

            // TRIANGLE USING LINES

// Null Constructor
TriangleLine tl1 = new TriangleLine();

// Parameterized Constructor
Point PA = new Point(0, 0);
Point PB = new Point(4, 0);
Point PC = new Point(2, 3);

Line line1 = new Line(PA, PB);
Line line2 = new Line(PB, PC);
Line line3 = new Line(PC, PA);

TriangleLine tl2 = new TriangleLine(line1, line2, line3);

// Copy Constructor
TriangleLine tl3 = new TriangleLine(tl2);

// Setters
tl2.setL1(line1);
tl2.setL2(line2);
tl2.setL3(line3);

// Getters
System.out.println("L1: " + tl2.getL1());
System.out.println("L2: " + tl2.getL2());
System.out.println("L3: " + tl2.getL3());

// toString
System.out.println("--Print TRIANGLE COMPOSED BY LINE--");
System.out.println("Null Constructor: " + tl1);
System.out.println("Parameterized Constructor: " + tl2);
System.out.println("Copy Constructor: " + tl3);}
    }