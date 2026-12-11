class Solution {
     List<List<Integer>>result=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        Backtrack(0,nums,new ArrayList<>());
        return result;     
    } 
    void Backtrack(int start,int nums[],List<Integer>current){
        result.add(new ArrayList<>(current));
    for(int i=start;i<nums.length;i++){
     current.add(nums[i]);
    Backtrack(i+1,nums,current);
current.remove(current.size()-1);
}
}
}