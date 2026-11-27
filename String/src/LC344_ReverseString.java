import java.util.Arrays;

public class LC344_ReverseString {

    public static void main(String[] args) {
        reverseString(new char[]{'h','e','l','l','o'});
    }
    public static void reverseString(char[] s) {

        for(int i =0 ; i< s.length/2 ; i++){
            int end = s.length-i-1;
            char temp = s[i];
            s[i] = s[end];
            s[end] = temp;
        }
        System.out.println(Arrays.toString(s));
    }
}