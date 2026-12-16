class Solution {
    int[][] visited;
    int m;
    int n;
    int maxA=0;
    public int maxAreaOfIsland(int[][] grid) {
        m=grid.length;
        n=grid[0].length;
        visited=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1 && visited[i][j]==0){
                    int a=dfs(grid,i,j);
                    maxA=(a>maxA)? a : maxA;
                }
            }
        }
        return maxA;
    }

    private int dfs(int[][] grid,int i, int j){
        if(i<0 || j<0 || i>=m || j>=n || visited[i][j]==1 || grid[i][j]==0){return 0;}
        visited[i][j]=1;
        return 1+dfs(grid,i-1,j)+dfs(grid,i+1,j)+dfs(grid,i,j-1)+dfs(grid,i,j+1);
    }
}
