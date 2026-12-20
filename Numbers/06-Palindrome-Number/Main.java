// Approach: Reverse and compare with original number
// Time Complexity: O(log n)
// Auxiliary Space Complexity: O(1)

class Main {
    public static void main(String[] args) {
        int a = 12345;
        int original = a;
        int rem = 0;
        int reverse = 0;

        while (a > 0) {
            rem = a % 10;
            a = a / 10;
            reverse = (reverse * 10) + rem;
        }

        if (reverse == original) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
