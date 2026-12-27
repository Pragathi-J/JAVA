import java.util.HashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int[] b = {30, 40, 50, 60, 70};
        HashSet<Integer> numbers = new HashSet<>();
        HashSet<Integer> common = new HashSet<>();
        for(int num:a){
            numbers.add(num);
        }        
        for(int num:b){
            if(numbers.contains(num)){
                common.add(num);
            }
        }
        System.out.println("Common elements: "+ common);
        System.out.println("Common element count: "+common.size());
    }
}
