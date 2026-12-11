class Solution {
    List<List<Integer>>result=new ArrayList<>();
    boolean[]used;
    public List<List<Integer>> permute(int[] nums) {
        used=new boolean[nums.length];
        permute(0,nums,new ArrayList<>());
        return result;
    }
        void permute(int start,int nums[],List<Integer>current){
            if(current.size()==nums.length){
                result.add(new ArrayList<>(current));
                return;
            }
            for(int i=start;i<nums.length;i++){
                if (used[i]){ 
                continue;
                }
                current.add(nums[i]);
                used[i]=true;
                permute(0,nums,current);
                used[i]=false;
                current.remove(current.size()-1);
            }
        } 
    }

