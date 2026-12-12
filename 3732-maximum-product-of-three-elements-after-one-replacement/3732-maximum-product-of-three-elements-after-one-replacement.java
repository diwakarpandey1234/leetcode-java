class Solution {
    public long maxProduct(int[] nums) {


        int largest=nums[0];
        int sec_largest=Integer.MIN_VALUE;

        for(int i=1;i<nums.length;i++){
            if(Math.abs(nums[i])>Math.abs(largest)){
                sec_largest=largest;
                largest=nums[i];
            }
            else if(Math.abs(largest)>=Math.abs(nums[i]) &&
             Math.abs(nums[i])>=Math.abs(sec_largest)){
                sec_largest=nums[i];
            }
        }

        if(sec_largest==Integer.MIN_VALUE){
            sec_largest=largest;
        }

        System.out.println(largest+" "+sec_largest);
        long res=1L*Math.abs(largest)*Math.abs(sec_largest)*100000;

        return res;
    }
}