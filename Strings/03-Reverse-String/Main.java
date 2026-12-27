class Main {
    public static void main(String[] args) {
        String s = "Hello World";
        int n = s.length();
        StringBuilder rev = new StringBuilder();
        for(int i=n-1;i>=0;i--){
            rev.append(s.charAt(i));
        }
        System.out.println(rev.toString());
    }
}
