// LeetCode 387. Expected O(n) time and O(k) space.
import java.util.HashMap;

class Main {
    public static void main(String[] args) {
        String s = "loveleetcode";
        HashMap<Character, Integer> frequency = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }

        int index = -1;
        for (int i = 0; i < s.length(); i++) {
            if (frequency.get(s.charAt(i)) == 1) {
                index = i; // We already have the index; no indexOf() needed.
                break;
            }
        }

        System.out.println(index);
    }
}
