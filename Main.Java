import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> grades = new ArrayList<>();

        System.out.println("================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("================================");

        System.out.print("Enter number of students: ");
        int count = sc.nextInt();
        sc.nextLine();

        if (count <= 0) {
            System.out.println("Please enter a valid number of students.");
            sc.close();
            return;
        }

        for (int i = 0; i < count; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            double grade;

            while (true) {
                System.out.print("Enter grade (0-100): ");

                if (sc.hasNextDouble()) {
                    grade = sc.nextDouble();
                    sc.nextLine();

                    if (grade >= 0 && grade <= 100) {
                        break;
                    }
                } else {
                    sc.nextLine();
                }

                System.out.println("Invalid grade! Enter a value from 0 to 100.");
            }

            names.add(name);
            grades.add(grade);
        }

        double total = 0;
        double highest = grades.get(0);
        double lowest = grades.get(0);

        for (double grade : grades) {
            total += grade;

            if (grade > highest) {
                highest = grade;
            }

            if (grade < lowest) {
                lowest = grade;
            }
        }

        double average = total / grades.size();

        System.out.println("\n================================");
        System.out.println("       STUDENT SUMMARY REPORT");
        System.out.println("================================");

        for (int i = 0; i < names.size(); i++) {
            System.out.printf("%d. %-20s Grade: %.2f%n",
                    i + 1, names.get(i), grades.get(i));
        }

        System.out.println("--------------------------------");
        System.out.printf("Average Grade : %.2f%n", average);
        System.out.printf("Highest Grade : %.2f%n", highest);
        System.out.printf("Lowest Grade  : %.2f%n", lowest);
        System.out.println("Total Students: " + names.size());
        System.out.println("================================");

        System.out.println("Report Generated Successfully!");

        sc.close();
    }
}