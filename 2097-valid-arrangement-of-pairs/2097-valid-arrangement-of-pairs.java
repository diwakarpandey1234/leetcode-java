class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,List<Integer>>adj = new HashMap<>();

        Map<Integer,Integer>indegree = new HashMap<>();
        Map<Integer,Integer>outdegree = new HashMap<>();

      
        for (int[] pair:pairs) {
            int u =pair[0];
            int v =pair[1];

            adj.computeIfAbsent(u,k->new ArrayList<>()).add(v);

            outdegree.put(u,outdegree.getOrDefault(u,0)+1);
            indegree.put(v,indegree.getOrDefault(v,0)+1);
        }

       
        int startNode =pairs[0][0];

        for (int node :outdegree.keySet()) {
            int in=indegree.getOrDefault(node,0);
            int out=outdegree.getOrDefault(node,0);

            if (out-in==1) {
                startNode=node;
                break;
            }
        }

        Stack<Integer>st =new Stack<>();
        List<Integer>path =new ArrayList<>();

        st.push(startNode);

        while (!st.isEmpty()){

            int node=st.peek();

            if (adj.containsKey(node)&&!adj.get(node).isEmpty()){

                int next =adj.get(node).remove(adj.get(node).size()-1);
                st.push(next);

            }else{

                path.add(st.pop());
            }
        }

        Collections.reverse(path);

        int[][] res =new int[pairs.length][2];

        for (int i =0;i<pairs.length;i++) {
            res[i][0]=path.get(i);
            res[i][1]=path.get(i+1);
        }

        return res;

    }
}