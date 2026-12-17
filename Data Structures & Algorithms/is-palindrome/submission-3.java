class Solution {
    public boolean isPalindrome(String s) {
        String clean=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();//a to z A to Z and 0-9 ke alawa jo hai use delete kro and bache hue ko lowercase mein replace kro
        String reverse=new StringBuilder(clean).reverse().toString();//stringbuilder ka reverse function use kra aur vapis string mein dal diya clean ko
        if(reverse.equals(clean)){
            return true;
        }
        else{
            return false;
        }
        }
        }
        

          
        
    

