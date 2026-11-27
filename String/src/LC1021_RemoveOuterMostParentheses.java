public class LC1021_RemoveOuterMostParentheses {

    public static void main(String[] args) {
        System.out.println(removeOuterParentheses("(()())(())(()(()))"));
    }
    public static String removeOuterParentheses(String s) {
        StringBuilder builder = new StringBuilder();
        int depth = 0;
        for(int i =0; i< s.length() ;i++){
            if(s.charAt(i)=='('){
                if(depth>0){
                    builder.append(s.charAt(i));
                }

                depth++;

            }else{
                depth--;
                if(depth>0){
                    builder.append(s.charAt(i));

                }
            }
        }
        return builder.toString();
    }
}