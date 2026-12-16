class Solution {
    int[][] visited;
    int count;
    int m;
    int n;
    public int numIslands(char[][] grid) {
        if(grid==null || grid.length==0|| grid[0].length==0){return 0;}
        m=grid.length;
        n=grid[0].length;
        count=0;
        visited = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && visited[i][j]==0){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }

    private void dfs(char[][] grid, int i, int j){
        if(i<0 || j<0 || i>=m || j>=n){return;}
        visited[i][j]=1;
        if(grid[i][j]=='1'){
            if(i+1<m && visited[i+1][j]==0){dfs(grid,i+1,j);}
            if(i-1>=0 && visited[i-1][j]==0){dfs(grid,i-1,j);}
            if(j+1<n && visited[i][j+1]==0){dfs(grid,i,j+1);}
            if(j-1>=0 && visited[i][j-1]==0){dfs(grid,i,j-1);}
        }

    }
}
