class Solution {
    public boolean checkInclusion(String s1, String s2) {
    HashMap<Character,Integer>required=new HashMap<>();
    HashMap<Character,Integer>window=new HashMap<>();
        for(int i=0;i<s1.length();i++){
            char c=s1.charAt(i);
            required.put(c,required.getOrDefault(c,0)+1);
        }
        int left=0;
        int right=0;
        while(right<s2.length()){ 
            char c2=s2.charAt(right);
            window.put(c2,window.getOrDefault(c2,0)+1);
            right++; 
        if(right-left>s1.length()){//window length= right-left
       char c3=s2.charAt(left);
       window.put(c3,window.get(c3)-1);
       if(window.get(s2.charAt(left))==0){ 
        window.remove(s2.charAt(left));
       }
        left++;
        }
      if ( required.equals(window)){
        return true;
      }    
        }
        return false;
    }
}
