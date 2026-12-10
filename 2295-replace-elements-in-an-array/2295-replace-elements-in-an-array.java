class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        for(int [] result : operations){
            int oldVal = result[0];
            int newVal = result[1];

            for(int i = 0; i<nums.length; i++){
                if(nums[i] == oldVal){
                    nums[i] = newVal;
                    break;
                }
            }
        }
        return nums;
    }
}