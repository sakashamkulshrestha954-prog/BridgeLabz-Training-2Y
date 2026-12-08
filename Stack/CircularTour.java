import java.util.LinkedList;
import java.util.Queue;

public class CircularTour {
    static class PetrolPump {
        int petrol;
        int distance;

        PetrolPump(int petrol, int distance) {
            this.petrol = petrol;
            this.distance = distance;
        }
    }

    public static int findStartingPoint(PetrolPump[] pumps) {
        int n = pumps.length;
        Queue<Integer> queue = new LinkedList<>();
        int currentPetrol = 0;
        int i = 0;
        int visitedCount = 0;

        while (visitedCount < n) {
            int index = i % n;
            queue.offer(index);
            currentPetrol += pumps[index].petrol - pumps[index].distance;
            visitedCount++;

            while (currentPetrol < 0 && !queue.isEmpty()) {
                int removed = queue.poll();
                currentPetrol -= (pumps[removed].petrol - pumps[removed].distance);
                visitedCount--;
                if (removed == n - 1) {
                    return -1;
                }
            }
            i++;
        }
        return queue.isEmpty() ? -1 : queue.peek();
    }

    public static void main(String[] args) {
        PetrolPump[] pumps = {
            new PetrolPump(4, 6),
            new PetrolPump(6, 5),
            new PetrolPump(7, 3),
            new PetrolPump(4, 5)
        };
        System.out.println(findStartingPoint(pumps));
    }
}
