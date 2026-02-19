import java.util.Scanner;

class Student {
    String name;
    int roll;
    double cgpa;

    Student(int roll, String name, double cgpa) {
        this.roll = roll;
        this.name = name;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("Roll " + roll + " Name " + name + " CGPA " + cgpa);
    }
}

public class E_Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of students");
        int n = sc.nextInt();
        Student[] arr = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter roll name cgpa");
            int roll = sc.nextInt();
            String name = sc.next();
            double cgpa = sc.nextDouble();
            arr[i] = new Student(roll, name, cgpa);
        }

        System.out.println("Details of students");
        for (Student s : arr) s.display();

        int idx = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i].cgpa < arr[idx].cgpa) idx = i;
        }
        System.out.println("Student with lowest cgpa " + arr[idx].name);
        sc.close();
    }
}