class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>stack=new Stack<>();
       for(int i=0;i<tokens.length;i++){
        if(tokens[i].equals("+")|| tokens[i].equals("-")||tokens[i].equals("/")||tokens[i].equals("*")){
        int a=stack.pop();
        int b=stack.pop();
        int result=0;
        if(tokens[i].equals("+")){
             result=a+b;
        }
        if(tokens[i].equals("-")){
            result=b-a;//kyuki bad wala number stack mein upr rhega
        }
        if(tokens[i].equals("*")){
            result=b*a;
        }
        
        if(tokens[i].equals("/")){
        result=b/a;//truncate towards 0 matlb decimal remove kro
       }
       
       stack.push(result);
        }
        else{
            stack.push(Integer.parseInt(tokens[i]));
        }//agr numbers hai operaters ni toh string se int type mein krdo
    }
    return stack.pop();
}
}