class Solution {
    List<List<Integer>>result=new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        possiblecom(0,candidates,new ArrayList<>(),0,target);
        return result;
    }
        void possiblecom(int start,int candidates[],List<Integer>current ,int sum,int target){
            if(sum==target){
            result.add(new ArrayList<>(current));
        }
        if(sum>target){
            return;
        }
        for(int i=start;i<candidates.length;i++){
            if(i>start&&candidates[i]==candidates[i-1]){
                continue;
            }
                sum+=candidates[i];
                current.add(candidates[i]);
                possiblecom(i+1,candidates,current,sum,target);
                current.remove(current.size()-1);
                sum-=candidates[i];
            }
            }
        }  
    

