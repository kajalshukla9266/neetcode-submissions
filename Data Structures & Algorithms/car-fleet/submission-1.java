class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double>stack=new Stack<>();
        int n=position.length;
        Integer[]order=new Integer[n];
        for(int i=0;i<n;i++){
            order[i]=i;//order name ke array mein dal diye kyuki aage comoare krne ke liye use krna hai
        }
            Arrays.sort(order,(a,b)->Integer.compare(position [b],position [a]));//descending order mein sort krdiye kyuki aage do ko compare krna hai 
            
            for(int j=0;j<n;j++){
                int i=order[j];//ye sorted hai
                double distance=target-position[i];
                double time=distance/speed[i];
            
            if(stack.isEmpty()||time>stack.peek()){
                stack.push(time);//alg time hai toh stack mein daldo new fleet bn jayegi
            }
            }
            return stack.size();//kyuki jitna size hoga utne naye fleets
            
        }
        }
        
        
    

