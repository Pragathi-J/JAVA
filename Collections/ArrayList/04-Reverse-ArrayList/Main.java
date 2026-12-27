import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        ArrayList<Integer> al = new ArrayList<>();

        int temp = 0;
        int m = 0;

        for (int num : a) {
            al.add(num);
        }

        int n = al.size();

        System.out.println("Original elements: " + al);

        for (int i = n - 1; i > m; i--) {
            temp = al.get(i);
            al.set(i, al.get(m));
            al.set(m, temp);
            m++;
        }

        System.out.println("Reversed elements: " + al);
    }
}
