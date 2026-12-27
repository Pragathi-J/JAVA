import java.util.HashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 10, 30, 20, 40, 50, 40};
        int unique = 0;
        int duplicate = 0;
        HashSet<Integer> numbers = new HashSet<>();
        for(int num:a){
            if(!numbers.add(num)){
                duplicate++;
            }
            else{
                unique++;
            }
        }
        System.out.println("Unique elements: "+numbers);
        System.out.println("Unique element count: "+unique);
        System.out.println("Duplicate element count: "+duplicate);
    }
}
