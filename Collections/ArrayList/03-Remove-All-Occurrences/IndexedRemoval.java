import java.util.ArrayList;

class IndexedRemoval {
    public static void main(String[] args) {
        int[] a = {10, 20, 20, 30, 20, 40, 50};
        int target = 20;

        ArrayList<Integer> number = new ArrayList<>();

        for (int num : a) {
            number.add(num);
        }

        System.out.println("Original elements: " + number);

        int originalSize = number.size();

        for (int i = 0; i < number.size(); i++) {
            if (number.get(i) == target) {
                number.remove(i);
                i--;
            }
        }

        int updatedSize = number.size();

        System.out.println("Updated elements: " + number);
        System.out.println("Removed element count: "
                + (originalSize - updatedSize));
    }
}
