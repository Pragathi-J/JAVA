import java.util.HashMap;
import java.util.Map;

class Main {
    public static void main(String[] args) {
        HashMap<Integer, Integer> frequency = new HashMap<>();
        int[] a = {10, 20, 10, 30, 20, 10};

        for (int num : a) {
            int count = frequency.getOrDefault(num, 0);
            count = count + 1;
            frequency.put(num, count);
        }

        System.out.println(frequency);

        // Iterate through keys
        for (int key : frequency.keySet()) {
            System.out.println("Key is: " + key);
        }

        // Iterate through values
        for (int value : frequency.values()) {
            System.out.println("Value is: " + value);
        }

        // Iterate through key-value pairs
        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}
