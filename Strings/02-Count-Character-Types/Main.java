import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        String s = "12345";
        int vowel =0;
        int consonant =0;
        int digit =0;
        int space =0;
        int special_ch =0;
        for(int i =0; i<s.length();i++){
            char n = s.charAt(i);
            if(Character.isLetter(n)){
                if(n=='a'||n=='e'||n=='i'||n=='o'||n=='u'||n=='A'||n=='E'||n=='I'||n=='O'||n=='U'){
                    vowel++;
                }
                else{
                    consonant++;
                }
            }
            else if(Character.isDigit(n)){
                digit++;
            }
            else if(Character.isWhitespace(n)){
                space++;
            }
            else{
                special_ch++;
            }
        }
        System.out.println("Vowels: "+vowel+"\nConsonants: "+consonant+"\nDigits: "+digit+"\nSpaces: "+space+"\nSpecial characters: "+special_ch);
    }
}
