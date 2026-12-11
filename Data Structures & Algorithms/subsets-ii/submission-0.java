class Solution {
    List<List<Integer>>result=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
subsetsWithDup(0,nums,new ArrayList<>());
return result;
 }
void subsetsWithDup(int start,int []nums,List<Integer>current){
    result.add(new ArrayList<>(current));
    for(int i=start;i<nums.length;i++){
        if(i>start&&nums[i]==nums[i-1]){
            continue;
        }
        current.add(nums[i]);
            subsetsWithDup(i+1,nums,current);
            current.remove(current.size()-1);
        }
    }
}   
    

