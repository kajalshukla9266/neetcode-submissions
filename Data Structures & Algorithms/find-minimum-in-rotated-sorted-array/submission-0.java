class Solution {
    public int findMin(int[] nums) {
       int start=0;
       int end=nums.length-1;
       while(start<end){
        int middle=start+(end-start)/2; 
       if(nums[middle]>nums[end]){
        start=middle+1;
       }
       else {
        end=middle;//min term middle mein ya leftside mein hai toh range middle se krdo
       }
       }
      return nums[start];//end tk range choti hote hote bs ek term bach jati hai  
    }
}
