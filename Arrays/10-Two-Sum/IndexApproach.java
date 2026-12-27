import java.util.HashMap;

class IndexApproach {
    public static void main(String[] args) {
        int[] a = {2, 7, 11, 15};
        int target = 9;
        boolean found = false;

        HashMap<Integer, Integer> hs = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            int comp = target - a[i];

            if (hs.containsKey(comp)) {
                System.out.println("Indexes: [" 
                    + hs.get(comp) + ", " + i + "]");

                found = true;
                break;
            }

            hs.put(a[i], i);
        }

        if (!found) {
            System.out.println("No pairs found");
        }
    }
}
