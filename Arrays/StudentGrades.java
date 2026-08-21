import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalStudents = scanner.nextInt();
        
        int[] physics = new int[totalStudents];
        int[] chemistry = new int[totalStudents];
        int[] maths = new int[totalStudents];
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
                physics[i] = p;
                chemistry[i] = c;
                maths[i] = m;
            }
        }
        
        for (int i = 0; i < totalStudents; i++) {
            percentages[i] = (physics[i] + chemistry[i] + maths[i]) / 3.0;
            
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
            System.out.println("Student " + (i + 1) + " -> Physics: " + physics[i] + ", Chemistry: " + chemistry[i] + ", Maths: " + maths[i] + ", Percentage: " + percentages[i] + "%, Grade: " + grades[i]);
        }
        scanner.close();
    }
}
