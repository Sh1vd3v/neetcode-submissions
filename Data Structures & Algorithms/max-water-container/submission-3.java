class Solution {
    public int maxArea(int[] heights) {
        int max = 0 ;

        int left = 0 , right = heights.length - 1;

        while(left < right){
            int ceil = heights[left] < heights[right] ? heights[left] : heights[right]; 
            max = Math.max(max , ceil * (right - left));

            if(heights[left] < heights[right]){
                left++;
            }
            else right--;
        }

        return max;
        
    }
}
