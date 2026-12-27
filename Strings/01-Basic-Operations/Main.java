import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        String s = "  Java Programming  ";
        System.out.println(s.length());
        String s2 = s.trim();
        System.out.println(s2);
        System.out.println(s2.length());
        System.out.println(s2.charAt(5));
        String up = s2.toUpperCase();
        System.out.println(up);
        String low = s2.toLowerCase();
        System.out.println(low);
        System.out.println(s2.contains("Java"));
        System.out.println(s2.contains("Python"));
        System.out.println(s2.indexOf('a'));
        System.out.println(s2.lastIndexOf('a'));
        String j = s2.substring(0,4);
        System.out.println(j);
        String p = s2.substring(5,16);
        System.out.println(p);
        String[] sp = s2.split(" ");
        System.out.println(Arrays.toString(sp));
        String rep = s2.replace("Java","Python");
        System.out.println(rep);
        for(int i=0;i<s2.length();i++){
            System.out.println(s2.charAt(i));
        }
        
    }
}
