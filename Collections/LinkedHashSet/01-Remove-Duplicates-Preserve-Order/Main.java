import java.util.LinkedHashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {30, 10, 40, 10, 20, 30, 50, 20};
        int duplicate =0;
        LinkedHashSet<Integer> numbers = new LinkedHashSet<>();
        for(int num:a){
            if(!numbers.add(num)){
                duplicate++;                
            }
        } 
        System.out.println("Unique elements: "+ numbers);
        System.out.println("Unique element count: "+ numbers.size());
        System.out.println("Duplicate element count: "+ duplicate);
    }
}
