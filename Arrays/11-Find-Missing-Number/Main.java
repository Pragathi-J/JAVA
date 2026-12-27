import java.util.HashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {};
        int n = a.length;
        HashSet<Integer> hs = new HashSet<>();
        for(int num:a){
            hs.add(num);
        }
        for(int i =0;i<=n;i++){
            if(!hs.contains(i)){
                System.out.println("Missing number: "+i);
            }
            
        }
    }
}
