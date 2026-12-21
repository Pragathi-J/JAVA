// Approach: Frequency counting using HashMap
// Expected Time Complexity: O(n)
// Auxiliary Space Complexity: O(k)
// k = number of distinct elements

import java.util.HashMap;

class Main {
    public static void main(String[] args) {
        HashMap<Integer, Integer> frequency = new HashMap<>();
        int[] a = {10, 20, 10, 30, 20, 10};

        for (int num : a) {
            int count = frequency.getOrDefault(num, 0);
            count = count + 1;
            frequency.put(num, count);
        }

        System.out.println(frequency);
    }
}
