class Solution {
    public boolean isValidSudoku(char[][] board) {
        int box=0;
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
           if  (board[i][j]=='.'){
           continue;
           }
           for(int k=0;k<9;k++){
        //rows
            if(i!=k&&board[i][j]==board[k][j]){
                return false;
            }
                if(j!=k&&board[i][j]==board[i][k]){//columns
                    return false;
                }
           }
                int rows =(i/3)*3;
                int cols=(j/3)*3;
                for(int r=rows;r<rows+3;r++){
                    for(int c=cols;c<cols+3;c++){
                        if(r==i&&c==j){ 
                            continue;
                        }
                      if (  board[i][j]==board[r][c]){
                        return false;
                      }
                    }
                }
            }
           }
            return true;
    } 
}

