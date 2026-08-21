import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        
        double[] weights = new double[n];
        double[] heights = new double[n];
        double[] bmis = new double[n];
        String[] statuses = new String[n];
        
        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextDouble();
            heights[i] = scanner.nextDouble();
        }
        
        for (int i = 0; i < n; i++) {
            bmis[i] = weights[i] / (heights[i] * heights[i]);
            
            if (bmis[i] <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmis[i] <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmis[i] <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        
        for (int i = 0; i < n; i++) {
            System.out.println("Height: " + heights[i] + ", Weight: " + weights[i] + ", BMI: " + bmis[i] + ", Status: " + statuses[i]);
        }
        
        scanner.close();
    }
}
