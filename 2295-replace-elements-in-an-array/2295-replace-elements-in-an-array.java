class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>hm=new HashMap<>();
       

        int m=operations.length;
        int n=nums.length;
        
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }

        
        for(int i=0;i<m;i++){
            int u=operations[i][0];
            int v=operations[i][1];

            if(hm.containsKey(u)){

                int idx=hm.get(u);
                nums[idx]=v;

                hm.remove(u);

                hm.put(v,idx);
            }
            
        }
        return nums;
    }
}