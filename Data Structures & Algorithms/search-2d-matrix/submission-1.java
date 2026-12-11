class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {//2D array mein m aur n nikalne ka tareeka
        int rows=matrix.length;
        int col=matrix[0].length;
        int rowstart=0;
        int rowsend=rows-1; 
        while(rowstart<=rowsend){
            int midrow=rowstart+(rowsend-rowstart)/2;
            if(target>matrix[midrow][col-1]){//agr target uss row ke last element se badi hai
                rowstart=midrow+1;//neeche jao
            }
            else if(target<matrix[midrow][0]){//agr target uss row ke first element se chota hai
                rowsend=midrow-1;//upr jao
            }
            else{
        //particular target array mil gya
        int start=0;
        int end =col-1;//horizontally dekhre hai midrow
        while(start<=end){
            int mid=start+(end-start)/2;
            if(matrix[midrow][mid]==target){
                return true;
            }
            else if(target>matrix[midrow][mid]){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return false;//element ni mili
    }
}
return false;//target row ni mila
    }
}

