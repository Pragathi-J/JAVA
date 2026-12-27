import java.util.LinkedHashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {30, 10, 20, 30, 40};
        int[] b = {20, 50, 10, 60, 50};
        LinkedHashSet<Integer> numbers = new LinkedHashSet<>();
        for(int num:a){
            numbers.add(num);              
        }
        for(int num:b){
            numbers.add(num);              
        }
        System.out.println("Union elements: "+ numbers);
        System.out.println("Union element count: "+ numbers.size());
    }
}
