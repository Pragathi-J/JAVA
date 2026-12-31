// LeetCode 242 — improved single-map increment/decrement approach.
// Expected O(n) time, O(k) auxiliary space.
import java.util.HashMap;

class SingleHashMap {
    public static void main(String[] args) {
        String s = "abc";
        String t = "acb";

        if (s.length() != t.length()) {
            System.out.println(false);
            return;
        }

        HashMap<Character, Integer> hs = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            hs.put(c, hs.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            hs.put(c, hs.getOrDefault(c, 0) - 1);
        }

        boolean isAnagram = true;
        for (int count : hs.values()) {
            if (count != 0) {
                isAnagram = false;
                break;
            }
        }
        System.out.println(isAnagram);
    }
}
