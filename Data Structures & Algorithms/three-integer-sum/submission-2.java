class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int left, right, sum;
        for(int i = 0 ; i < nums.length; i++){
            
            if( i > 0 && nums[i-1] == nums[i]) continue;
            left = i+1;
            right = nums.length-1;
            while(left<right){
                sum = nums[left]+nums[right];
                
                System.out.println("in here" + sum);
                if(sum == -nums[i]){
                    ans.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    
                    left++;
                    right--;

                    while(left<right && nums[left-1] == nums[left]) left++;
                    while(left<right && nums[right+1] == nums[right]) right--;
                }
                else if(sum > -nums[i]){
                    right --;
                }
                else{
                    left++;
                }
            }
        }
        return ans;
        
    }
}
