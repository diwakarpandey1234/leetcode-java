class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum=0;
        for(int i=0;i<nums.length;i++){
            totalSum+=nums[i];
        }
        long avg_diff=Long.MAX_VALUE;
        int idx=-1;
        int n=nums.length;
        long preSum=0;
        for(int i=0;i<n;i++){
           preSum+=nums[i];
           long lastElementsSum=totalSum-preSum;
           long first_avg=preSum/(i+1);
           long last_avg=0;

           if((n-i-1)>0){
            last_avg=lastElementsSum/(n-i-1);
           }
          
           long abs_diff=Math.abs(last_avg-first_avg);

           if(avg_diff>abs_diff){
            avg_diff=abs_diff;
            idx=i;
           }
        }

        return idx;
    }
}