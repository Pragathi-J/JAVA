// Expected Time Complexity: O(n)
// Auxiliary Space Complexity: O(k)

import java.util.HashMap;
import java.util.Map;

class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 10, 30, 20, 10, 40, 50};

        if (a.length == 0) {
            System.out.println("No elements");
            return;
        }

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : a) {
            int count = frequency.getOrDefault(num, 0);
            count = count + 1;
            frequency.put(num, count);
        }

        int max = 0;
        int element = 0;

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                element = entry.getKey();
            }
        }

        System.out.println("Most frequent element: " + element);
        System.out.println("Frequency: " + max);
    }
}
