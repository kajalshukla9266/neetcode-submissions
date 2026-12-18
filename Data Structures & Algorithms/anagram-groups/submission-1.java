
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>>map=new HashMap<>();
        for(String s : strs){
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String sortedarr= new String(ch);
            if(!map.containsKey(sortedarr)){
                map.put(sortedarr,new ArrayList<>());
            
            }
            map.get(sortedarr).add(s);
        }
       return new ArrayList<>(map.values()); 
    }
}
