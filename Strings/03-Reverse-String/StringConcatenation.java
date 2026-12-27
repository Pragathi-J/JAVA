class StringConcatenation {
    public static void main(String[] args) {
        String s = "Hello World";
        int n = s.length();
        String rev = new String();
        for(int i=n-1;i>=0;i--){
            rev+=s.charAt(i);
        }
        System.out.println(rev);
    }
}
