import java.util.Scanner;

class Rectangle {
    double length;
    double breadth;
    double area;
    double perimeter;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    void calculate() {
        area = length * breadth;
        perimeter = 2 * (length + breadth);
    }

    void display() {
        System.out.println("Area " + area);
        System.out.println("Perimeter " + perimeter);
    }
}

public class D_Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length and breadth");
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        Rectangle r = new Rectangle(l, b);
        r.calculate();
        r.display();
        sc.close();
    }
}
