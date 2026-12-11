class Solution {
    public int reverseBits(int n) {
        int reverseBits=0;
        for(int i=0;i<32;i++){
        int rem=n&1;
            reverseBits=reverseBits*2+(rem);
            n=n>>>1;
        }
        return reverseBits;
    }
}
