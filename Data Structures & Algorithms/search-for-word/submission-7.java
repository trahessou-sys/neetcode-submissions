class Solution {
    int[][] visit;
    char[][] boar;

    public boolean exist(char[][] board, String word) {
        boar=board;
        visit=new int[board.length][board[0].length];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]==word.charAt(0)){
                    if(dfs(word,0,i,j)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean dfs(String word, int idx, int i, int j){
        if(idx==word.length()){
            return true;
        }
        if(i>=boar.length || j>=boar[0].length || j<0 || i<0){
            return false;
        }
        if(visit[i][j]==1){return false;}
        if(boar[i][j]!=word.charAt(idx)){
            return false;
        }
        visit[i][j]=1;
        if(dfs(word,idx+1,i+1,j)||dfs(word,idx+1,i-1,j)||dfs(word,idx+1,i,j+1)||dfs(word,idx+1,i,j-1)){
            visit[i][j]=0;
            return true;
        }
        visit[i][j]=0;
        return false;

    }
}
