// Approach: Trial division with early termination
// Best-case Time Complexity: O(1)
// Worst-case Time Complexity: O(n)
// Auxiliary Space Complexity: O(1)

class Main {
    public static void main(String[] args) {
        int a = 0;
        int count = 0;

        if (a > 1) {
            for (int i = 2; i < a; i++) {
                if (a % i == 0) {
                    count++;
                    break;
                }
            }

            if (count >= 1) {
                System.out.println("Not Prime");
            } else {
                System.out.println("Prime");
            }
        } else {
            System.out.println("Not Prime");
        }
    }
}
