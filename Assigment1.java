import java.util.Scanner;
public class Assigment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int assignment, quiz, midterm, finalExam;
        double finalScore;

        System.out.println("=====================");
        System.out.print("Enter Assignment Score: ");
        assignment = sc.nextInt();
        System.out.print("Quiz: ");
        quiz = sc.nextInt();
        System.out.print("Midterm: ");
        midterm = sc.nextInt();
        System.out.print("Final Exam: ");
        finalExam = sc.nextInt();
        System.out.println("=====================");

        System.out.println("=====================");
        if (assignment > 100 || quiz > 100 || midterm > 100 || finalExam > 100) {
            System.out.println("Score Invalid.");

        } else {
            finalScore = (assignment * 0.2) + (quiz * 0.2) + (midterm * 0.3) + (finalExam * 0.3);
            System.out.println("Your final score is: " + finalScore);
            System.out.println("=====================");
            if (finalScore >= 80) {
                System.out.println("Grade: A");
            } else if (finalScore >= 73) {
                System.out.println("Grade: B+");
            } else if (finalScore >= 65) {
                System.out.println("Grade: B");
            } else if (finalScore >= 60) {
                System.out.println("Grade: C+");
            } else if (finalScore >= 50) {
                System.out.println("Grade: C");
            } else if (finalScore >= 39) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: E");
            }
            System.out.println("=====================");
            System.out.println("=====================");
            if (finalScore >= 60) {
            System.out.println("You passed the course.");

            } else {
                System.out.println("You failed the course.");

        }
        System.out.println("=====================");

        sc.close();
    }

    }
}
