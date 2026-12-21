import java.util.HashMap;

class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> marks = new HashMap<>();

        marks.put("Rahul", 80);
        marks.put("Priya", 90);
        marks.put("Sneha", 85);

        System.out.println("Inserted all three students: " + marks);

        System.out.println("Priya's marks: " + marks.get("Priya"));

        marks.put("Rahul", 95);
        System.out.println("Updated Rahul's marks: " + marks);

        System.out.println("Does Sneha exist? " +
                           marks.containsKey("Sneha"));

        marks.remove("Sneha");
        System.out.println("Removed Sneha: " + marks);

        System.out.println("HashMap: " + marks);
        System.out.println("HashMap size: " + marks.size());

        // Practice getOrDefault()
        System.out.println(marks.getOrDefault("Rahul", 0));
        System.out.println(marks.getOrDefault("Sneha", 0));
        System.out.println(marks.getOrDefault("Sneha", 50));

        System.out.println("Final size: " + marks.size());
    }
}
