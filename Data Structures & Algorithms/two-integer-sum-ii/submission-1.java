class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int sum=0;
        int []ans=new int[2];
        int left=0;
        int right=numbers.length-1;
        while(left<right){
sum=numbers[left]+numbers[right];
if(sum==target){
     ans[0]=left+1;//kyuki ques ne bola hai 1 index se start krna hai
ans[1]=right+1;
return ans;
}
   else if (sum<target){
    left++;
   }
   else{
       right--;
   }     
 
    }
                return ans;
            }
}  
    

