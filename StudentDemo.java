import java.util.Scanner;

class Student {
    String usn;
    String name;

    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void displayDetails() {
        System.out.println("USN  : " + usn);
        System.out.println("Name : " + name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            students[i] = new Student();
            students[i].acceptDetails(sc);
        }

        System.out.println("\n--- Student Details ---");

        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
            System.out.println();
        }

        System.out.println("Name: Preetham V");
        System.out.println("USN : 1BM26CS537-T");

        sc.close();
    }
}