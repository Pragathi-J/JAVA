// Approach: Square-root optimization using boolean flag
// Best-case Time Complexity: O(1)
// Worst-case Time Complexity: O(sqrt(n))
// Auxiliary Space Complexity: O(1)

class Optimized {
    public static void main(String[] args) {
        int a = 97;
        boolean isPrime = true;

        if (a > 1) {
            for (int i = 2; i * i <= a; i++) {
                if (a % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (!isPrime) {
                System.out.println("Not Prime");
            } else {
                System.out.println("Prime");
            }
        } else {
            System.out.println("Not Prime");
        }
    }
}
