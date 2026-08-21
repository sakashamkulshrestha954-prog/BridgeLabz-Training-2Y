import java.util.Scanner;

public class DigitAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        
        int tempNum = Math.abs(number);
        while (tempNum != 0) {
            if (index == maxDigit) {
                break;
            }
            digits[index] = tempNum % 10;
            index++;
            tempNum /= 10;
        }
        
        int largest = 0;
        int secondLargest = 0;
        
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        
        System.out.println("Largest: " + largest);
        System.out.println("Second Largest: " + secondLargest);
        
        scanner.close();
    }
}
