public class TriangleLine {

    private Line L1;
    private Line L2;
    private Line L3;

    // null Constructor
    public TriangleLine() {
        this.L1 = new Line();
        this.L2 = new Line();
        this.L3 = new Line();
    }

    // Parameterized Constructor
    public TriangleLine(Line L1, Line L2, Line L3) {
        this.L1 = L1;
        this.L2 = L2;
        this.L3 = L3;
    }

    // Copy Constructor
    public TriangleLine(TriangleLine obj) {
        this.L1 = obj.L1;
        this.L2 = obj.L2;
        this.L3 = obj.L3;
    }

    // Setters
    public void setL1(Line L1) {
        this.L1 = L1;
    }

    public void setL2(Line L2) {
        this.L2 = L2;
    }

    public void setL3(Line L3) {
        this.L3 = L3;
    }

    // Getters
    public Line getL1() {
        return L1;
    }

    public Line getL2() {
        return L2;
    }

    public Line getL3() {
        return L3;
    }

    // Show
    public void show() {
        System.out.println("L1 = " + L1);
        System.out.println("L2 = " + L2);
        System.out.println("L3 = " + L3);
    }
     // toString

   

    @Override
public String toString() {
    return "L1 = " + L1 + "\n" +
           "L2 = " + L2 + "\n" +
           "L3 = " + L3;
}}