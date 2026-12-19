// Approach: Index-based for loop
// Time Complexity: O(n)
// Space Complexity: O(1)

class Main {
    public static void main(String[] args) {
        int[] a = {15, -28, 12, 45, -7, 32, 19};

        int largest = a[0];

        for (int i = 1; i < a.length; i++) {
            if (largest < a[i]) {
                largest = a[i];
            }
        }

        System.out.println("Largest element: " + largest);
    }
}
