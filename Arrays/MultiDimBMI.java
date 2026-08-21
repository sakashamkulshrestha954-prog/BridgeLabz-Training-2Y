import java.util.Scanner;

public class MultiDimBMI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];
        
        for (int i = 0; i < number; i++) {
            double weight = scanner.nextDouble();
            double height = scanner.nextDouble();
            
            if (weight < 0 || height < 0) {
                System.out.println("Please enter positive values.");
                i--;
            } else {
                personData[i][0] = weight;
                personData[i][1] = height;
            }
        }
        
        for (int i = 0; i < number; i++) {
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            
            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        
        for (int i = 0; i < number; i++) {
            System.out.println("Weight: " + personData[i][0] + ", Height: " + personData[i][1] + ", BMI: " + personData[i][2] + ", Status: " + weightStatus[i]);
        }
        scanner.close();
    }
}
