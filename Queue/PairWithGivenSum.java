import java.util.HashSet;
import java.util.Set;

public class PairWithGivenSum {
    public static boolean hasPairWithSum(int[] arr, int target) {
        Set<Integer> visited = new HashSet<>();
        for (int num : arr) {
            if (visited.contains(target - num)) {
                return true;
            }
            visited.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {10, 15, 3, 7};
        int target = 17;
        System.out.println(hasPairWithSum(arr, target));
    }
}
