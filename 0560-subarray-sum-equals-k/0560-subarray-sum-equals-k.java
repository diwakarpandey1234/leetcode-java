class Solution {
    public int subarraySum(int[] arr, int K) {
        int cnt=0;
        HashMap<Integer,Integer>hm=new HashMap<>();
        hm.put(0,1);
        int preSum=0;

        for(int i=0;i<arr.length;i++){
            preSum+=arr[i];

            int rem=preSum-K;
            cnt += hm.getOrDefault(rem, 0);
            hm.put(preSum,hm.getOrDefault(preSum,0)+1);
        }
        
        return cnt;
    }
}