import java.util.ArrayList;
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 20, 30, 20, 40, 50};
        int target = 20;
        int count = 0;
        ArrayList<Integer> number = new ArrayList<>();
        for(int num:a){
            if(num!=target){
                number.add(num);
            }
            else{
                count++;
            }
        }
        System.out.println("Original elements: "+Arrays.toString(a));
        System.out.println("Updated elements: "+number);
        System.out.println("Removed element count: "+count);
    }
}
