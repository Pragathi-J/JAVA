import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        int[] a = {0, 10, 0, 20, 30, 0, 40};
        ArrayList<Integer> al = new ArrayList<>();

        for (int num : a) {
            al.add(num);
        }

        System.out.println("Original elements: " + al);

        int position = 0;
        int temp = 0;

        for (int i = 0; i < al.size(); i++) {
            if (al.get(i) != 0) {
                temp = al.get(position);
                al.set(position, al.get(i));
                al.set(i, temp);

                position++;
            }
        }

        System.out.println("Final elements: " + al);
    }
}
