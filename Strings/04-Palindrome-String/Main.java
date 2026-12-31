// Two pointers, case-sensitive. Best O(1), worst O(n) time; O(1) space.
class Main {
    public static void main(String[] args) {
        String s = "abba";
        int left = 0;
        int right = s.length() - 1;
        boolean isPal = true;

        while (left < right) {
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                isPal = false;
                break;
            }
        }

        if (isPal) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
