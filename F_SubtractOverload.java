public class F_SubtractOverload {
    int subtract(int a, int b) {
        return a - b;
    }

    int subtract(int a, int b, int c) {
        return a - b - c;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    public static void main(String[] args) {
        F_SubtractOverload s = new F_SubtractOverload();
        System.out.println(s.subtract(10, 3));
        System.out.println(s.subtract(20, 5, 4));
        System.out.println(s.subtract(5.5, 2.2));
    }
}