


public class LC8_StringToInteger {
    public static void main(String[] args) {
       System.out.println(myAtoi("    -042")) ;
    }
    public static  int myAtoi(String str) {
        int res = 0; // in case of no reading

        StringBuilder builder = new StringBuilder();

        String s = str.trim(); // ignoring spaces by trimming it
        int n = s.length();
        //check -ve
        // check charAt[0] = -ve / numeric --> append

        if(s.charAt(0)=='-' || Character.isDigit(s.charAt(0)) && s.charAt(0)!='0' ){
            builder.append(s.charAt(0));
        }

        //skipping 0
        for(int i = 1; i< n ; i++){
            if(Character.isDigit(s.charAt(i)) && s.charAt(i)!='0'){
                builder.append(s.charAt(i));
            }
        }
        return Integer.valueOf(builder.toString());
    }
}