import java.util.Arrays;

public class LC2149_RearrangeArrayElementsBySign {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(rearrangeArray(new int[]{3, 1, -2, -5, 2, -4})));
    }
    public static int[] rearrangeArray(int[] nums) {
        int[] res = new int[nums.length];
        int p =0;
        int n = 1;
        for(int i =0; i< nums.length ; i++){

            if(nums[i]>0){
                res[p] = nums[i];
                p+=2;
            }
            else{
                res[n] = nums[i];
                n+=2;
            }
        }

        return res;
    }
}