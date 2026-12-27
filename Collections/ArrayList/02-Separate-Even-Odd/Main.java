import java.util.ArrayList;
class Main {
    public static void main(String[] args) {
        int[] a = {10, 15, 20, 7, 8, 13, 30, 5};
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();
        for(int num:a){
            if((num%2)==0){
                even.add(num);
            }
            else{
                odd.add(num);
            }
        }
        System.out.println("Even elements: "+even);
        System.out.println("Odd elements: "+odd);
        System.out.println("Even count: "+even.size());
        System.out.println("Odd count: "+odd.size());
    }
}
