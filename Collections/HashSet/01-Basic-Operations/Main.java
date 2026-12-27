import java.util.HashSet;
class Main {
    public static void main(String[] args) {
        int[] a ={10, 20, 30, 10, 40, 20};
        HashSet<Integer> numbers = new HashSet<>();
        for(int num:a){
            numbers.add(num);
        }
        System.out.println("Initial HashSet: "+numbers);
        System.out.println("Does 30 exist: "+numbers.contains(30));
        System.out.println("Does 50 exist: "+numbers.contains(50));
        numbers.remove(20);
        System.out.println("After removing 20: "+numbers);
        System.out.println("Size: "+numbers.size());
        System.out.println("Elements: ");
        for(int num:numbers){
            System.out.println(num);
        }
        numbers.clear();
        System.out.println("Is empty after clearing: " + numbers.isEmpty());
        
    }
}
