class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>>result=new ArrayList<>();
        partition(s,new ArrayList<>(),result,0);
            return result;
        }
        void partition(String s,List<String>current,List<List<String>>result,int start){  
          if(start==s.length()){
            result.add(new ArrayList<>(current));
            return;
          }
        for(int i=start;i<s.length();i++){
          String partitionelements=s.substring(start,i+1);
          if(isPalindrome(partitionelements)){
          current.add(partitionelements);
          partition(s,current,result,i+1);
          current.remove(current.size()-1);
          }
        }
}
    boolean isPalindrome(String partitionelements){
      int left=0;
      int right=partitionelements.length()-1;
          while(left<right){
           if(partitionelements.charAt(left)!=partitionelements.charAt(right)){
         return false;
           }
        left++;
        right--;
           }
           return true;
          }
        }
        
    

