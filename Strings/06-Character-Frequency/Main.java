// Expected O(n) time; O(k) auxiliary space for k distinct characters.
import java.util.HashMap;
import java.util.Map;

class Main {
    public static void main(String[] args) {
        String s = "a b";
        HashMap<Character, Integer> hs = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int count = hs.getOrDefault(c, 0);
            count += 1;
            hs.put(c, count);
        }

        if (hs.isEmpty()) {
            System.out.println("Empty map");
        }
        for (Map.Entry<Character, Integer> entry : hs.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
