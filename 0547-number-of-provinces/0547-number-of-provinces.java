class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int n=isConnected.length;
        if(n==1)return 1;
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(isConnected[i][j]==1){
                     adj.get(i).add(j);
                adj.get(j).add(i);
                }
               
            }
        }
        boolean[] visited=new boolean[n];
        //ArrayList<Integer> ans=new ArrayList<>();
        int cnt=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j && !visited[i]){
                    cnt++;
                    dfs(i,adj,visited);
                }
            }
        }
        return cnt;
    }
    public void dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean[] visited){
        visited[node]=true;
        for(int x:adj.get(node)){
            if(!visited[x]){
                dfs(x,adj,visited);
            }
        }

    }
}