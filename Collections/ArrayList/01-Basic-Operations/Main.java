import java.util.ArrayList;
class Main {
    public static void main(String[] args) {
        ArrayList<Integer> number = new ArrayList<>();
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(20);
        number.add(40);
        System.out.println("Add 10, 20, 30, 20, 40: "+number);
        System.out.println("Get element at index 2: "+number.get(2));
        System.out.println("Update element at index 1 to 25 "+number.set(1,25)+" : "+number);
        number.add(1,15);
        System.out.println("Insert 15 at index 1: "+number);
        System.out.println("Check whether 30 exists: "+number.contains(30));
        System.out.println("Check whether 50 exists: "+number.contains(50));
        System.out.println("Find index of 30: "+number.indexOf(30));
        System.out.println("Remove element at index 2: "+number.remove(2)+":"+number);
        System.out.println("Print size: "+number.size());
        System.out.println("Traverse using enhanced for loop ");
        for(int num:number){
            System.out.println(num);
        }
        number.clear();
        System.out.println("Clear ArrayList: "+number);
        System.out.println("Check whether empty: "+number.isEmpty());
    }
}
