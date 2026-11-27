public class LC13_RomanToInteger {

    public static void main(String[] args) {
        System.out.println(romanToInt("MCMXCIV"));
    }
    public static int romanToInt(String s) {
        int res =0;
        int n = s.length();
        for(int i =0; i<n ; i++){
            int current = getValue(s.charAt(i));

            if(i<n-1 && current < getValue(s.charAt(i+1)) ){
                res-=current;
            }
            else{
                res+=current;
            }

        }
        return res;
    }

    private static int getValue(char ch){
        return switch (ch) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> 0;
        };
    }
}