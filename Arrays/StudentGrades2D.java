import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalStudents = scanner.nextInt();
        
        int[][] marks = new int[totalStudents][3];
        double[] percentages = new double[totalStudents];
        char[] grades = new char[totalStudents];
        
        for (int i = 0; i < totalStudents; i++) {
            int p = scanner.nextInt();
            int c = scanner.nextInt();
            int m = scanner.nextInt();
            
            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Please enter positive values.");
                i--;
            } else {
                marks[i][0] = p;
                marks[i][1] = c;
                marks[i][2] = m;
            }
        }
        
        for (int i = 0; i < totalStudents; i++) {
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            
            if (percentages[i] >= 80) {
                grades[i] = 'A';
            } else if (percentages[i] >= 70) {
                grades[i] = 'B';
            } else if (percentages[i] >= 60) {
                grades[i] = 'C';
            } else if (percentages[i] >= 50) {
                grades[i] = 'D';
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
            } else {
                grades[i] = 'R';
            }
        }
        
        for (int i = 0; i < totalStudents; i++) {
            System.out.println("Student " + (i + 1) + " -> Physics: " + marks[i][0] + ", Chemistry: " + marks[i][1] + ", Maths: " + marks[i][2] + ", Percentage: " + percentages[i] + "%, Grade: " + grades[i]);
        }
        scanner.close();
    }
}
