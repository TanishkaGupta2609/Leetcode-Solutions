class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        
        int prev=image[sr][sc];
        if(prev==color)return image;
        dfs(sr,sc,prev,color,image);
        return image;
    }
    public void dfs(int row,int col,int prev,int cur,int[][] image ){
        if(row<0 || col<0 || row>=image.length || col>=image[0].length){
            return;
        }
        if(image[row][col]!=prev)return;
        image[row][col]=cur;
        dfs(row-1,col,prev,cur,image);
        dfs(row+1,col,prev,cur,image);
        dfs(row,col-1,prev,cur,image);
        dfs(row,col+1,prev,cur,image);
    }
}