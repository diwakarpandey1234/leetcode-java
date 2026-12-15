class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        boolean[][] vis=new boolean[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==0)vis[i][j]=true;
            }
        }
        ArrayList<ArrayList<Integer>>res=new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!vis[i][j]){
                    // ArrayList<Integer>indexes=new ArrayList<>(;
                    int[] indexes=new int[4];
                    
                    indexes[0]=i;indexes[1]=j;indexes[2]=i;indexes[3]=j;
                    dfs(indexes,i,j,vis,land,n,m);
                    ArrayList<Integer>temp=new ArrayList<>();
                    temp.add(indexes[0]);
                    temp.add(indexes[1]);
                    temp.add(indexes[2]);
                    temp.add(indexes[3]);
                    res.add(temp);
                    
                }
            }
        }

        int n_len=res.size();
        int m_len=4;
        int[][] result=new int[n_len][m_len];
        for(int i=0;i<n_len;i++){
             for(int j=0;j<m_len;j+=1){
                result[i][j]=res.get(i).get(j);
             }
        }
        return result;
    }




    void dfs(int[] indexes,int row,int col,boolean[][] vis,int[][] land,int n,int m){

            if(row<0||row>=n||col<0||col>=m||vis[row][col]||land[row][col]==0) return;

            if(land[row][col]==1){
                vis[row][col]=true;
                if(row>indexes[2]){
                    indexes[2]=row;
                }
                if(col>indexes[3])indexes[3]=col;
            }
            
            dfs(indexes,row+1,col,vis,land,n,m);
            dfs(indexes,row,col+1,vis,land,n,m);
             
    }
}