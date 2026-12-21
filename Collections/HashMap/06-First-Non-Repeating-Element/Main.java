// Approach: HashMap and second array traversal
// Expected Time Complexity: O(n)
// Auxiliary Space Complexity: O(k)

import java.util.HashMap;

class Main {
    public static void main(String[] args) {
        int[] a = {4, 5, 4, 6, 5, 7};
        boolean found = false;

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : a) {
            int count = frequency.getOrDefault(num, 0);
            count = count + 1;
            frequency.put(num, count);
        }

        for (int num : a) {
            if (frequency.get(num) == 1) {
                System.out.println("First non-repeating element: " + num);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating element");
        }
    }
}
