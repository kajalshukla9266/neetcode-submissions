class Solution {
    List<String>result=new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        generateParenthesis(0,0,n,new StringBuilder(),result);
            return result;
        }
        void generateParenthesis(int open,int close,int n, StringBuilder current,List<String>result){
            if(close>open){
                return;
            }
            if(open<n){
                current.append('(');
                generateParenthesis(open+1,close,n,current,result);
                current.deleteCharAt(current.length()-1);
            }
            if(close<open){
                current.append(')');
                generateParenthesis(open,close+1,n,current,result);
                current.deleteCharAt(current.length()-1);
            }
            if(open==n&&close==n){
                result.add(current.toString());
                return ;
            } 
            }
        }
        
    

