import java.util.Scanner;

public class NumberAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }
        
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                System.out.println("negative");
            } else if (numbers[i] == 0) {
                System.out.println("zero");
            } else {
                if (numbers[i] % 2 == 0) {
                    System.out.println("even");
                } else {
                    System.out.println("odd");
                }
            }
        }
        
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("equal");
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("greater");
        } else {
            System.out.println("less");
        }
        scanner.close();
    }
}
