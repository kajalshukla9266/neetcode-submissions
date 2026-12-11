class Solution {
    List<List<Integer>>result=new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        backtrack(0,nums,new ArrayList<>(),0,target);
        return result;
    }
       void backtrack(int start,int nums[],List <Integer> current,int sum ,int target){
        if(sum==target){
            result.add(new ArrayList<>(current));
            return;
        }
       if (sum>target){
        return;
       }
        for(int i=start;i<nums.length;i++){
             sum+=nums[i];
             current.add(nums[i]);
             backtrack(i,nums,current,sum,target);
             current.remove(current.size()-1);
             sum-=nums[i];
        }
    }
}
