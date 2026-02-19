public class G_RectangleOverload {
    double length;
    double breadth;

    G_RectangleOverload() {
        length = 0;
        breadth = 0;
    }

    G_RectangleOverload(double l, double b) {
        length = l;
        breadth = b;
    }

    double area() {
        return length * breadth;
    }

    public static void main(String[] args) {
        G_RectangleOverload r1 = new G_RectangleOverload();
        System.out.println("Default rectangle area " + r1.area());
        G_RectangleOverload r2 = new G_RectangleOverload(5, 3);
        System.out.println("Parameterized rectangle area " + r2.area());
    }
}
