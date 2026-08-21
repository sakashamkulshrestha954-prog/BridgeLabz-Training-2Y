import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] values = new double[10];
        double total = 0.0;
        int index = 0;
        
        while (true) {
            if (index == 10) {
                break;
            }
            double entry = scanner.nextDouble();
            if (entry <= 0) {
                break;
            }
            values[index] = entry;
            index++;
        }
        
        for (int i = 0; i < index; i++) {
            System.out.println(values[i]);
            total += values[i];
        }
        System.out.println("Total: " + total);
        scanner.close();
    }
}
