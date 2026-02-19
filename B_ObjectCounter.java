public class B_ObjectCounter {
    private static int count = 0;

    public B_ObjectCounter() {
        count++;
    }

    public static int getCount() {
        return count;
    }

    public static void main(String[] args) {
        B_ObjectCounter a = new B_ObjectCounter();
        B_ObjectCounter b = new B_ObjectCounter();
        B_ObjectCounter c = new B_ObjectCounter();
        System.out.println("Number of objects created " + B_ObjectCounter.getCount());
    }
}
