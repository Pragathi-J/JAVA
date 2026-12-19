// Approach: Index-based for loop
// Time Complexity: O(n)
// Space Complexity: O(1)

class Main {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7};

        int even = 0;
        int odd = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even numbers count: " + even);
        System.out.println("Odd numbers count: " + odd);
    }
}
