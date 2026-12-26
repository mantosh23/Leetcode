class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        int j = 0;
        int res = 0;
        while(j < nums.length){
            if(nums[i] != nums[j]){
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                res++;
            }
            j++;
        }
        return res+1;
    }
}