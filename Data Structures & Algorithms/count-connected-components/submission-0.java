class Solution {
    public int countComponents(int n, int[][] edges) {

        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0 ; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i =0; i<edges.length; i++){
                int currNode = edges[i][0];
                int connectingNode = edges[i][1];
                adj.get(currNode).add(connectingNode);
                adj.get(connectingNode).add(currNode);
        }


        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i=0; i<n; i++){
                if(!visited[i]){
                    dfs(adj, visited, n, i);
                    count++;
                }
        }
        return count;
    }
    

    public void dfs(List<List<Integer>> adj, boolean[] visited, int n, int source){
     
     visited[source] = true;
     for(int u : adj.get(source)){
        if(!visited[u]){
            dfs(adj, visited, n, u);
        }
    
     }

   }
}

