import java.util.HashSet;
class Main {
    public static void main(String[] args) {
        int[] a = {1,2,3,4};
        boolean found = false;
        HashSet<Integer> numbers = new HashSet<>();
        for(int num:a){
            if(!numbers.add(num)){
                System.out.println("First repeating element: "+num);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("No repeating element");
        }
        
    }
}
