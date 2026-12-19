class Solution {
    public int[] productExceptSelf(int[] nums) {


        int n = nums.length;
        int [] ans = new int[n];
        int [] pf = new int[n];
        int product = 1;
        for(int i = 0 ; i < n ; i++){
            pf[i] = nums[i] * product;
            product = product * nums[i];
           // System.out.println(pf[i]);
        }

        
        product = 1;
        for(int i = n-1; i > 0 ; i--){
            ans[i] = pf[i-1] * product;
            product *= nums[i];
        }
        ans[0] = product;
        return ans;
        

    }
}  
