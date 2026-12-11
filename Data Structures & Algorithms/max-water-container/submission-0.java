class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int right=heights.length-1;//kyuki array of heights se length le lenge
        int maxArea=0;
        while(left<right){
          int width=right-left;
         int  h=Math.min(heights[left],heights[right]);
         int Area=(h*width);
         maxArea=Math.max(maxArea,Area);
        
         if(heights[left]<heights[right]){
            left++;
         }
         else{
            right--;
         }
        }
         return maxArea;
         }
        }
        
        
    

