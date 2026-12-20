class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        ArrayList<ArrayList<Integer>>list=new ArrayList<>();
        int n=intervals.length;
        if(intervals.length==1)return intervals;
        
        for(int i=0;i<n;i++){
            
            int a=intervals[i][0];
            int b=intervals[i][1];
            if(list.size()==0){
               ArrayList<Integer> temp = new ArrayList<>();
                temp.add(a);
                temp.add(b);
                list.add(temp);
            }else{
                int aa=list.get(list.size()-1).get(0);
                int bb=list.get(list.size()-1).get(1);
                if(bb>=a){
                   int corrected_b=Math.max(bb,b);
                   list.get(list.size()-1).set(1,corrected_b);
                }else{
                   ArrayList<Integer> temp = new ArrayList<>();
                   temp.add(a);
                   temp.add(b);
                   list.add(temp);
                }
            }
            

        }
        int m=list.size();
        int[][]  res=new int[m][2];
        for(int i=0;i<m;i++){
            int a=list.get(i).get(0);
            int b=list.get(i).get(1);

            res[i][0]=a;
            res[i][1]=b;
        }
       
        return res;
    }
}