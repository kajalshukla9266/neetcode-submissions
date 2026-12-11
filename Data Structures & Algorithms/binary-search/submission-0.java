class Solution {
    public int search(int[] nums, int target) {
        int start=0;
        int end=nums.length-1;
        //middle term
        while(start<=end){
            int midterm=start+(end-start)/2;
            if(nums[midterm]>target){
                end=midterm-1;
            }
            else if(nums[midterm]<target){
                
                start=midterm+1;
            }
            else{
                return midterm;
            }
        }
        return -1;
    }
}
