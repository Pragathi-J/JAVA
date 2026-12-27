import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 20, 10};

        ArrayList<Integer> al = new ArrayList<>();

        for (int num : a) {
            al.add(num);
        }

        int left = 0;
        int right = al.size() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (al.get(left).equals(al.get(right))) {
                left++;
                right--;
            } else {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
