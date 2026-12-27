import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {30, 10, 20, 10, 30, 40, 20, 50};
        System.out.println("Original elements: "+ Arrays.toString(a));
        ArrayList<Integer> al = new ArrayList<>(); 
        HashSet<Integer> hs = new HashSet<>(); 
        for (int num : a) {
            if(hs.add(num)){
                al.add(num);
            }
        }
        int count = a.length - al.size();
        System.out.println("Unique elements: "+ al);
        System.out.println("Duplicate count: "+ count);
    }
}
