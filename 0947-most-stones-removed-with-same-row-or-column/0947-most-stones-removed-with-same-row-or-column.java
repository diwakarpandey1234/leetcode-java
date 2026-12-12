class DisjointSet{
    List<Integer>size=new ArrayList<>();
    List<Integer>parent=new ArrayList<>();

    public DisjointSet(int V){
          for (int i = 0; i < V; i++) {
              size.add(1);
              parent.add(i);
          }
    }

    public int findUPar(int node){
        if(node==parent.get(node))return node;

        int ulp=findUPar(parent.get(node));
        parent.set(node,ulp);
        return parent.get(node);

    }


    public void unionBySize(int u,int v){
        int ulp_u=findUPar(u);
        int ulp_v=findUPar(v);
        if(ulp_u==ulp_v)return;

        if(size.get(ulp_u)<size.get(ulp_v)){
            parent.set(ulp_u,ulp_v);
            size.set(ulp_v,size.get(ulp_v)+size.get(ulp_u));

        }else{
            parent.set(ulp_v,ulp_u);
            size.set(ulp_u,size.get(ulp_v)+size.get(ulp_u));
        }
    }
}

class Solution {
    public int removeStones(int[][] stones) {
        int maxRow=0;
        int maxCol=0;
        for(int i=0;i<stones.length;i++){
           
              maxRow=Math.max(maxRow,stones[i][0]);
              maxCol=Math.max(maxCol,stones[i][1]);
           
        }

        DisjointSet ds=new DisjointSet(maxRow + maxCol + 2);
        HashMap<Integer,Integer>stonesNode=new HashMap<>();
        for(int i=0;i<stones.length;i++){
            int nodeRow=stones[i][0];
            int nodeCol=stones[i][1]+maxRow+1;
            ds.unionBySize(nodeRow,nodeCol);
            stonesNode.put(nodeRow,1);
            stonesNode.put(nodeCol,1);
        }

        int cnt=0;
       for (Map.Entry<Integer, Integer> it : stonesNode.entrySet()) {
            if(ds.findUPar(it.getKey())==it.getKey())cnt++;
        }
        return stones.length-cnt;
    }
}