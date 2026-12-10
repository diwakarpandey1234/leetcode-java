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



class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
          int n=accounts.size();
          DisjointSet ds=new DisjointSet(n);
          HashMap<String,Integer>hm=new HashMap<>();

          for(int i=0;i<n;i++){
            for(int j=1;j<accounts.get(i).size();j++){
                String mail=accounts.get(i).get(j);
                if(!hm.containsKey(mail)){
                     hm.put(mail,i);
                }else{
                    ds.FindUSize(i,hm.get(mail));
                }
            }
          }

          List<String>[]mergedEmail=new ArrayList[n];

          for(int i=0;i<n;i++){
            mergedEmail[i]=new ArrayList<String>();
          }

          for(Map.Entry<String,Integer>it:hm.entrySet()){
            String mail=it.getKey();
            int node=ds.FindUPar(it.getValue());

            mergedEmail[node].add(mail);
          }

          List<List<String>>res=new ArrayList<>();

          for(int i=0;i<n;i++){
            if(mergedEmail[i].size()==0)continue;

            Collections.sort(mergedEmail[i]);

            List<String>temp=new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            for(String it:mergedEmail[i]){
                temp.add(it);
            }
            res.add(temp);
          }

          return res;
    }
}