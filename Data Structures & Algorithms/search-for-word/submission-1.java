class Solution {
    public boolean exist(char[][] board, String word) {
                for(int i=0;i<board.length;i++){
                for(int j=0;j<board[0].length;j++){
                    if(exist(i,j,board,word,0)){
            return true;
            }
                }
                }
                return false;
    }
        boolean exist(int row,int column,char[][]board,String word,int index){  
            if(index==word.length()){
                return true;
            }
            if(column>=board[0].length){
                return false;
            }
            if(row>=board.length){
        return false;
            }
            if(column<0){
                return false;
            }
            if(row<0){
                return false;
                }
                if(board[row][column]!=word.charAt(index)){
                    return false;
                }
                board[row][column]=0;//reuse ni krna toh ek ek char check krke 0 kr denge taki dubara use na use kre
    if( exist(row,column+1,board,word,index+1)||  exist(row,column+1,board,word,index+1)||exist(row+1,column,board,word,index+1)||exist(row-1,column,board,word,index+1)||exist(row,column-1,board,word,index+1)){
        return true;
    }
    board[row][column]=word.charAt(index);
    return false;//character ko pehle jese kr diya->reset agr word ni mila toh 0 kiye use character ko pehle jese krenge taki next way se jaye ab
}  
}

    
