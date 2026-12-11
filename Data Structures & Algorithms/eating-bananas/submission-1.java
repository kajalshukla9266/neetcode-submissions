class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        //k ki value given array mein se hi koi si hogi
        Arrays.sort(piles);
        int speedstart=1;//k
        int speedend=piles[piles.length-1];//sbse badi length of piles
        int result=speedend;//max speed
        while(speedstart<=speedend){
            int midspeed=speedstart+(speedend-speedstart)/2;
        
        long totalhrs=0;//much larger range
            for(int i=0;i<piles.length;i++){
            totalhrs+=(piles[i]+(long)midspeed-1)/midspeed;//standard formula used to round up instead piles[i]/midspeed
            }
           if (totalhrs<=h){ 
            result=midspeed;
            speedend=midspeed-1;
           }
            else{ 
                speedstart=midspeed+1;
            }
        }
        return result;
        
    }
}
