class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            dfs(board,i,n-1);
            dfs(board,i,0);
        }
        for(int i=0;i<n;i++){
            dfs(board,m-1,i);
            dfs(board,0,i);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O')board[i][j]='X';
                else if(board[i][j]=='#')board[i][j]='O';
            }
        }
    }
    public void dfs(char[][] board,int i,int j){
        if(i<0 || j<0 || i>=board.length || j>=board[0].length ||board[i][j]!='O')return;
        board[i][j]='#';
        dfs(board,i+1,j);
         dfs(board,i-1,j);
          dfs(board,i,j+1);
           dfs(board,i,j-1);
    }
}