import java.util.Scanner;

public class ReverseNumberArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        
        int temp = Math.abs(number);
        int count = 0;
        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }
        
        int[] digits = new int[count];
        temp = Math.abs(number);
        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        
        int[] reverseDigits = new int[count];
        for (int i = 0; i < count; i++) {
            reverseDigits[i] = digits[count - 1 - i];
        }
        
        for (int i = count - 1; i >= 0; i--) {
            System.out.print(reverseDigits[i]);
        }
        System.out.println();
        
        scanner.close();
    }
}
