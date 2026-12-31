// LeetCode 125: ignore non-alphanumeric characters and case.
// Best O(1), worst O(n) time; O(1) auxiliary space.
class Main {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        int left = 0;
        int right = s.length() - 1;
        boolean isPal = true;

        while (left < right) {
            char ch = Character.toLowerCase(s.charAt(left));
            char ch2 = Character.toLowerCase(s.charAt(right));

            if (!Character.isLetterOrDigit(ch)) {
                left++;
            } else if (!Character.isLetterOrDigit(ch2)) {
                right--;
            } else if (ch == ch2) {
                left++;
                right--;
            } else {
                isPal = false;
                break;
            }
        }

        System.out.println(isPal ? "Palindrome" : "Not Palindrome");
    }
}
