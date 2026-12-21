// Approach: Single traversal using boolean flag
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(1)

class Main {
    public static void main(String[] args) {
        int[] a = {5, 5, 3, 5};

        if (a.length < 2) {
            System.out.println("No second-largest element");
            return;
        }

        int first = a[0];
        int second = Integer.MIN_VALUE;
        boolean foundSecond = false;

        for (int num : a) {
            if (num > first) {
                second = first;
                first = num;
                foundSecond = true;
            } else if (num < first &&
                       (!foundSecond || num > second)) {
                second = num;
                foundSecond = true;
            }
        }

        if (foundSecond) {
            System.out.println("Second largest element: " + second);
        } else {
            System.out.println("No second-largest element");
        }
    }
}
