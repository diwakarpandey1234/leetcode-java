class  Pair{
    int first;
    int sec;
    Pair(int first,int sec){
        this.first=first;
        this.sec=sec;
    }
}

class Tuple1{
    int stop;
    int node;
    int dist;
    Tuple1(int stop,int node,int dist){
        this.stop=stop;
        this.node=node;
        this.dist=dist;
    }
}

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<Pair>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<Pair>());

        }
        for(int i=0;i<flights.length;i++){

            int u=flights[i][0];
            int v=flights[i][1];
            int cost=flights[i][2];

            adj.get(u).add(new Pair(v,cost));
        }


        PriorityQueue<Tuple1>pq=new PriorityQueue<>((a,b) -> a.dist - b.dist);
        pq.add(new Tuple1(0,src,0));
        //int[][] =new  int[k+2][n];
        
        int[][] total_cost = new int[k + 2][n];

        for (int[] row : total_cost) {
            Arrays.fill(row, (int) 1e9);
        }

        total_cost[0][src]=0;

        while(!pq.isEmpty()){
            Tuple1 it =pq.poll();
            int stop=it.stop;
            int node=it.node;
            int cost=it.dist;

            if (node == dst) {
                return cost;
            }

            if (stop == k + 1) continue;

            if (cost > total_cost[stop][node]) continue;

            for(Pair p:adj.get(node)){
                int adjNode=p.first;
                int ediff=p.sec;

                if(stop<k + 1 &&
                 cost+ediff<total_cost[stop+1][adjNode]){
                    total_cost[stop+1][adjNode]=cost+ediff;
                    pq.offer(new Tuple1(stop+1,adjNode,cost+ediff));
                }
            }
        }
       // if(total_cost[dst]==(int)(1e9))return -1;
        return -1;
    }
}