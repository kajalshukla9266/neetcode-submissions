class Solution {
    public List<String> letterCombinations(String digits) {
        List<String>result=new ArrayList<>();
         String map[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"}; if((!digits.isEmpty())){ 
        printcomb(digits,"",0,result,map);
         }
        return result;
    }
        void printcomb(String digits,String combination,int idx,List<String>result,String[]map){
                    if(idx==digits.length()){ 
            result.add(combination);
        return ;
        }
            char currentchar=digits.charAt(idx);
            String mapping=map[currentchar-'0'];
        for(int i=0;i<mapping.length();i++){
      printcomb(digits,combination+mapping.charAt(i),idx+1,result,map);
        }
    }
}

