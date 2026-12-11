class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Arrays.sort(nums);
        int count=1;
        int longest=1;
        for(int i=0;i<nums.length-1;i++){//length-1 kyuki hm ek number aage check krre hai toh i+1 hora hai har bar jo last value ke liye exist ni krega toh ek step pehle hi loop close kr denge
            if(nums[i+1]==nums[i]+1){//consecutive nums check krne ke liye +1 krna pdega dono side se (kya next num current wale se bada hai??)
count++;
            }else if
               ( nums[i+1]==nums[i]){//kya dono same hai?
                continue;
               }
               else{
                count=1;
               }
               longest=Math.max(longest,count);
            }
            return longest;
        }
    }


