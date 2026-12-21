// Approach: LinkedHashMap preserving insertion order
// Expected Time Complexity: O(n)
// Auxiliary Space Complexity: O(k)

import java.util.LinkedHashMap;
import java.util.Map;

class LinkedHashMapApproach {
    public static void main(String[] args) {
        int[] a = {40, 20, 40, 30, 20, 10};
        boolean found = false;

        LinkedHashMap<Integer, Integer> frequency =
                new LinkedHashMap<>();

        for (int num : a) {
            int count = frequency.getOrDefault(num, 0);
            count = count + 1;
            frequency.put(num, count);
        }

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First non-repeating element: " +
                                   entry.getKey());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating element");
        }
    }
}
