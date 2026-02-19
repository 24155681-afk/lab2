import java.util.Scanner;

public class A_EvenOddCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 integers");
        int even = 0;
        int odd = 0;
        for (int i = 0; i < 10; i++) {
            int x = sc.nextInt();
            if (x % 2 == 0) even++;
            else odd++;
        }


        System.out.println("Even count " + even);
        System.out.println("Odd count " + odd);
        sc.close();
    }
}
