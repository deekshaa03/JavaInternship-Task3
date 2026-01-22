import java.util.Scanner;

public class StudentResultSystem {
    // Method to validate marks
    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }
    // Method to calculate percentage
    public static double calculatePercentage(int totalMarks, int subjects) {
        return (double) totalMarks / subjects;
    }
    // Method to assign grade using if-else
    public static char assignGrade(double percentage) {
        if (percentage >= 90)
            return 'A';
        else if (percentage >= 75)
            return 'B';
        else if (percentage >= 60)
            return 'C';
        else if (percentage >= 40)
            return 'D';
        else
            return 'F';
    }
    // Method to display grade description using switch
    public static void displayGradeDescription(char grade) {
        switch (grade) {
            case 'A':
                System.out.println("Grade: A (Excellent)");
                break;
            case 'B':
                System.out.println("Grade: B (Very Good)");
                break;
            case 'C':
                System.out.println("Grade: C (Good)");
                break;
            case 'D':
                System.out.println("Grade: D (Pass)");
                break;
            case 'F':
                System.out.println("Grade: F (Fail)");
                break;
            default:
                System.out.println("Invalid Grade");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nEnter Student Name (or type EXIT to stop): ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("EXIT")) {
                break;
            }
            int subjects = 3;
            int totalMarks = 0;
            for (int i = 1; i <= subjects; i++) {
                System.out.print("Enter marks for subject " + i + ": ");
                int marks = sc.nextInt();
                if (!isValidMarks(marks)) {
                    System.out.println("Invalid marks! Please enter marks between 0 and 100.");
                    i--;
                    continue;
                }
                totalMarks += marks;
            }
            sc.nextLine();
            double percentage = calculatePercentage(totalMarks, subjects);
            char grade = assignGrade(percentage);
            System.out.println("\n----- Result Summary -----");
            System.out.println("Student Name : " + name);
            System.out.println("Total Marks  : " + totalMarks);
            System.out.println("Percentage   : " + percentage + "%");
            displayGradeDescription(grade);
            System.out.println("--------------------------");
        }
        sc.close();
        System.out.println("\nProgram Ended.");
    }
}
