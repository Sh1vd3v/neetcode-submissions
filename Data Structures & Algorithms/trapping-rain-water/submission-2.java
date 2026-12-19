/**
    Two pointer approach
**/
class Solution {
    public int trap(int[] height) {

        int l = 0 , r = height.length - 1 , ceil = 0, water = 0 ;

        while(l < r){

            int minLevel = height[l] < height [r] ? height[l++] : height[r--];
            ceil = Math.max(ceil, minLevel);
            water += ceil - minLevel;

        }
        return water;
        
    }
}
