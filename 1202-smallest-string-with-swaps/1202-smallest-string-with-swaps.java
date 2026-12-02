record Pair(int index, char character){}
class DSU{
    int[] parent;
    int[] size;
    public DSU(int n){
        parent = new int[n];
        size = new int[n];
        for(int i=0;i<n;i++){
            parent[i] = i;
            size[i] = 1;
        }
    }
    public void union(int u, int v){
        int ulp_u = find_ulp(u);
        int ulp_v = find_ulp(v);
        if(ulp_u == ulp_v)return;
        if(size[ulp_u]>size[ulp_v]){
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        }else{
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        }
    }

    public int find_ulp(int node){
        if(parent[node]==node)return node;
        return parent[node] = find_ulp(parent[node]);
    }
}
class Solution {
   
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        DSU dsu = new DSU(n);

        for(List<Integer> pair: pairs)
            dsu.union(pair.get(0),pair.get(1));
        
        for(int i=0;i<n;i++)
            dsu.find_ulp(i);
        
        List<List<Pair>> list = new ArrayList<>();
        
        int [] vis = new int[n];

        for(int i=0;i<n;i++)
            list.add(new ArrayList<>());
        
        for(int i=0;i<n;i++){
            list.get(dsu.parent[i]).add(new Pair(i,s.charAt(i)));
        }

        char[] ans = new char[n];

        for(List<Pair> temp : list){
            Collections.sort(temp,(a,b)->Character.compare(a.character(),b.character()));
            List<Pair> indexTemp = new ArrayList<>(temp);
            Collections.sort(indexTemp,(a,b)->Integer.compare(a.index(),b.index()));
            for(int i = 0;i<temp.size(); i++){
                ans[indexTemp.get(i).index()] = temp.get(i).character();
            }
        }

        // System.out.println(list);
        return new String(ans);
        
    }
}