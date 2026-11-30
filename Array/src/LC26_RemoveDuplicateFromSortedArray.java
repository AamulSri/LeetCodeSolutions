public class LC26_RemoveDuplicateFromSortedArray {

    public static void main(String[] args) {
        System.out.println(removeDuplicates(new int[] {0,0,1,1,1,2,2,3,3,4}));
    }
    public static int removeDuplicates(int[] nums) {
        int i = 0;
        int index = 1;
        for(int j = i+1 ; j< nums.length ; j++){
            if(nums[i]==nums[j]){
                continue;
            }
            else{
                nums[index] = nums[j];
                index++;
                i++;
            }
        }
        return index;
    }
}