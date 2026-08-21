import java.util.Scanner;

public class OddEvenSplitter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        
        if (number <= 0) {
            System.out.println("Error: Not a natural number.");
            scanner.close();
            return;
        }
        
        int size = number / 2 + 1;
        int[] evenArray = new int[size];
        int[] oddArray = new int[size];
        int evenIndex = 0;
        int oddIndex = 0;
        
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenArray[evenIndex] = i;
                evenIndex++;
            } else {
                oddArray[oddIndex] = i;
                oddIndex++;
            }
        }
        
        for (int i = 0; i < oddIndex; i++) {
            System.out.println(oddArray[i]);
        }
        for (int i = 0; i < evenIndex; i++) {
            System.out.println(evenArray[i]);
        }
        scanner.close();
    }
}
