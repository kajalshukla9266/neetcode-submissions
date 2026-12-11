class Solution {
    public int trap(int[] height) {
    if(height==null||height.length==0){
        return 0;
    }
    int n=height.length;
        int res=0;
        int rightmax[]=new int[n];
        rightmax[n-1]=height[n-1];//last value height ki value khud hogi
    for(int i=n-2;i>=0;i--){//n-2 kyuki n-1 already fix krdiya
       rightmax[i]=Math.max(height[i],rightmax[i+1]);
    }
    int leftmax=0;
    for(int i=0;i<n;i++){
        leftmax=Math.max(leftmax,height[i]);
    res+= Math.min(leftmax,rightmax[i])-height[i];   
        }
        return res;
}
}  
      
    

