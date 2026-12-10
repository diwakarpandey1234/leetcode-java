class DisjointSet{

    List<Integer>parent=new ArrayList<>();
    List<Integer>size=new ArrayList<>();

    public DisjointSet(int n){
        for(int i=0;i<n;i++){
            parent.add(i);
            size.add(1);
        }
    }

    public int FindUPar(int node){
        if(node==parent.get(node))return node;

        int ulP=FindUPar(parent.get(node));
        parent.set(node,ulP);
        return parent.get(node);
    }

    public void FindUSize(int u,int v){

        int ulp_u=FindUPar(u);
        int ulp_v=FindUPar(v);

        if(ulp_u==ulp_v) return;

        if(size.get(ulp_u)<size.get(ulp_v)){
              parent.set(ulp_u,ulp_v);
              size.set(ulp_v,size.get(ulp_u)+size.get(ulp_v));
        }else{
              parent.set(ulp_v,ulp_u);
              size.set(ulp_u, size.get(ulp_u)+size.get(ulp_v));

        }
    }
}


class Edge implements Comparable<Edge>{
    int wt;
    int src;
    int dest;
    
    public Edge(int wt,int src,int dest){
         this.src=src;
         this.dest=dest;
         this.wt=wt;
    }
public int compareTo(Edge edge) {
    return Integer.compare(this.wt, edge.wt);
}
}


class Solution {

    private int distance(int[][] points, int a, int b) {
        return Math.abs(points[a][0] - points[b][0]) + Math.abs(points[a][1] - points[b][1]);
    }


    public int minCostConnectPoints(int[][] points) {

        if (points == null || points.length == 0) return 0;


        ArrayList<Edge>list=new ArrayList<>();
        for (int i = 0; i < points.length - 1; i++) {
            for (int j = i+1; j < points.length; j++) {
                list.add(new Edge(distance(points, i, j), i, j));
            }
        }
        Collections.sort(list);
        int mstCost=0;
        DisjointSet ds = new DisjointSet(points.length);

        for(int i=0;i<list.size();i++){
             int wt=list.get(i).wt;
             int src=list.get(i).src;
             int dest=list.get(i).dest;

             if(ds.FindUPar(src)!=ds.FindUPar(dest)){
                mstCost+=wt;
                ds.FindUSize(src,dest);
             }
        }

        return mstCost;
    }
}