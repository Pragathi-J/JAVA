// Approach: Enhanced for loop (for-each)
// Time Complexity: O(n)
// Space Complexity: O(1)

class EnhancedForLoop {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7};

        int even = 0;
        int odd = 0;

        for (int i : a) {
            if (i % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even numbers count: " + even);
        System.out.println("Odd numbers count: " + odd);
    }
}
