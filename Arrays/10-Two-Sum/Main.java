import java.util.HashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {-3,1,4,6};
        int target = 3;
        boolean found = false;
        HashSet<Integer> hs = new HashSet<>(); 
        System.out.println("Pairs with target sum: ");
        for (int num : a) {
            int comp = target - num;
            if(hs.contains(comp)){
                System.out.println(comp+"+"+num+"="+target);
                found = true;
            }
            hs.add(num);
        }
        if(!found){
            System.out.println("No pairs found");
        }
    }
}
