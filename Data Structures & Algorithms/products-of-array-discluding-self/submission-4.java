class Solution {
    public int[] productExceptSelf(int[] nums) {

        int [] pre = new int[nums.length];
        pre[0] = nums[0];
        for(int i = 1 ; i < nums.length; i++){

            pre[i] = nums[i] * pre[i-1];
        }

        int right = 1;
        for(int i = nums.length - 1 ; i > 0; i--){
            pre[i] = pre[i-1] * right;
            right = right * nums[i];    
        }
        pre[0] = right;

        return pre;
    }
}  

/**

    1 ,2 ,4 , 6
    1 ,2 ,8 , 48
     48  ,24  , 12  , 8

**/
