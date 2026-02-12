public class GradeExample {
    public static void main(String[] args) {
        int marks = 85;  // Mention the marks here
        char grade;

        if (marks >= 90) {
            grade = 'O';   // Outstanding
        } else if (marks >= 80) {
            grade = 'E';   // Excellent
        } else if (marks >= 70) {
            grade = 'A';
        } else if (marks >= 60) {
            grade = 'B';
        } else {
            grade = 'C';
        }

        System.out.println("Grade: " + grade);
    }
}
