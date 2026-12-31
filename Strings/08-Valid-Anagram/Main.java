// LeetCode 242 — two HashMap approach, originally solved independently.
// Expected O(n) time and O(k) auxiliary space.
import java.util.HashMap;

class Main {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";

        if (s.length() != t.length()) {
            System.out.println(false);
            return;
        }

        HashMap<Character, Integer> hs = new HashMap<>();
        HashMap<Character, Integer> hs2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            hs.put(c, hs.getOrDefault(c, 0) + 1);

            char c2 = t.charAt(i);
            hs2.put(c2, hs2.getOrDefault(c2, 0) + 1);
        }

        System.out.println(hs.equals(hs2));
    }
}
