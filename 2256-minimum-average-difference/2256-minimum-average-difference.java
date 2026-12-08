class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for(int i = 0; i<n; i++){
            totalSum += nums[i];
        }
        long preSum = 0;
        int minDiff = Integer.MAX_VALUE;
        int resultIdx = 0;

        for(int i = 0; i<n; i++){
            preSum += nums[i];
            long allSum = totalSum - preSum;
            long leftAvg = preSum/(i+1);
            long rightAvg = (i==n-1) ? 0 : allSum / (n - i-1);
            int currentDiff = (int) Math.abs(leftAvg - rightAvg);
            if(currentDiff < minDiff){
                minDiff = currentDiff;
                resultIdx = i;
            }
        }
        return resultIdx;
    }
}