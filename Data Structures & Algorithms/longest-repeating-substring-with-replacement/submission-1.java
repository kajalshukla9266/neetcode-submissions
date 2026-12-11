class Solution {
    public int characterReplacement(String s, int k) {
        int left=0;
        int right=0;
        int maxfreq=0;
        int longest=0;
        int replacement=0;
        int freq[]=new int[26];
        while(right<s.length()){
           freq[s.charAt(right)-'A']++;
           maxfreq=Math.max(maxfreq,freq[s.charAt(right)-'A']);
            replacement=(right-left+1)-maxfreq;
           while(replacement>k){
            freq[s.charAt(left)-'A']--;
            left++;
            replacement=(right-left+1)-maxfreq;
           }
           longest=Math.max(longest,right-left+1);    
           right++;      
        }
        return longest;
    }
    }
