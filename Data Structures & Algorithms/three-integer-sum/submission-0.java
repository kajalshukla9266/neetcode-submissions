class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(i>0&&nums[i]==nums[i-1]){
                continue;
            }
            int left=i+1;
            int right=n-1;
            while(left<right){
           int res=nums[i]+nums[left]+nums[right];         
        if(res==0){          result.add(Arrays.asList(nums[i],nums[left],nums[right]));
            left++;
            right--;
        while(left<right&&nums[left]==nums[left-1]){
            left++;
        }
        while(left<right&&nums[right]==nums[right+1]){ 
            right--;
 }
        }
        else if(res<0){
            left++;
        }
        else{
            right--;
        }  
    }
}
        return result;     
    }
}

