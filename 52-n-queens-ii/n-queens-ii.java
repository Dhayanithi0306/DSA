class Solution {
    int[][] mat;
    // List<List<String>> ans = new ArrayList<>();
    int ans;
    int n;

    private void dfs(int col){
        if(col==n){
            ans++;
            return ;
        }

        for(int i=0;i<n;i++){
            if(!isValid(i,col)) continue;
            mat[i][col] = 1;
            dfs(col+1);
            mat[i][col] = 0;
        }
    }
    
    private boolean isValid(int row , int col){
        int i = row , j = col-1;
        
        // row check
        while(j >= 0){
            if(mat[i][j--] == 1) return false;
        }

        // upper diagonal
        i = row - 1;
        j = col - 1;

        while(i >= 0 && j >= 0){
            if(mat[i--][j--] == 1) return false;
        }

        // lower diagonal
        i = row + 1;
        j = col - 1 ;

        while( i < n && j >= 0){
            if(mat[i++][j--] == 1) return false;
        }

        return true;
    }
    public int totalNQueens(int n) {
        this.n = n;
        mat = new int[n][n];
        
        dfs(0);
        return ans;
    }
}