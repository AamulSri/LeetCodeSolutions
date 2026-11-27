
public class LC125_ValidPalindrome {

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
    }
    public static boolean isPalindrome(String s) {
        s = s.toLowerCase();
        if(s==null || s.length()==0 || s.isEmpty()){
            return true;
        }

        int start = 0;
        int end = s.length()-1;

        while(start<end){

            while(start < end && !Character.isLetterOrDigit(s.charAt(start))){
                ++start;
            }
            while(start < end && !Character.isLetterOrDigit(s.charAt(end))){
                --end;
            }
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }
            ++start;
            --end;
        }
        return true;
    }
}