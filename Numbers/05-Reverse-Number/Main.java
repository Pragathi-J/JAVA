// Approach: Arithmetic operations using while loop
// Time Complexity: O(log n)
// Auxiliary Space Complexity: O(1)

class Main {
    public static void main(String[] args) {
        int a = 12345;
        int rem = 0;
        int reverse = 0;

        while (a > 0) {
            rem = a % 10;
            a = a / 10;
            reverse = (reverse * 10) + rem;
        }

        System.out.println(reverse);
    }
}
