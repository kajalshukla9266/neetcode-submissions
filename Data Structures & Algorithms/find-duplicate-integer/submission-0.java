class Solution {
    public int findDuplicate(int[] nums) {
        //hare and turtle approach
        //dono ko starting mein rkho array ke
        int slow=nums[0];
        int fast=nums[0];
        do{
            slow=nums[slow];//yani ki slow (index value)should be value at nums
            fast=nums[nums[fast]];
         } while( slow!=fast);//agr ni mile matlb dublicate ni mila toh lets check just 1 position ahead each time
            int slow2=nums[0];
                while(slow2!=slow){
                    slow=nums[slow];
                    slow2=nums[slow2];
                }
                return slow;
            
            }
        }
        
    

