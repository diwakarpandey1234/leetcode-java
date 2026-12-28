class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;

        int[] diff=new int[n+1];

        for(int i=0;i<n;i++){
            int v=lights[i];
            if(v>0){
                int left=Math.max(0,i-v);
                int right=Math.min(n-1,i+v);

                diff[left]++;
                if(right<n){
                    diff[right+1]--;
                    
                }
            }
        }
        boolean[] covered=new boolean[n];
        int active=0;

        for(int i=0;i<n;i++){
            active+=diff[i];
            covered[i]=active>0;
            
        }

        int answer=0;
        int  i=0;
        while(i<n){
            if(covered[i]){
                i++;
                continue;
            }
            answer+=1;
            int center=Math.min(i+1,n-1);
            int reach=Math.min(n-1,center+1);
            i=reach+1;
            
        }
        

     return answer;
        
    }
}