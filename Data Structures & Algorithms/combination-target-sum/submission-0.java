class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        helper(nums, 0, target, new ArrayList<>(), ans, 0);

        return ans;
        
    }

    private void helper(int[] nums, int sum , int x, ArrayList<Integer> curr, List<List<Integer>> ans, int index){

        if(sum == x){
            ans.add(new ArrayList<Integer>(curr));
            return;
        }

        if(sum > x) return;

        for(int i = index ; i < nums.length; i++){
            curr.add(nums[i]);
            sum+= nums[i];
            helper(nums, sum, x, curr, ans, i);
            sum-= nums[i];
            curr.remove(curr.size() - 1);
        }


    }
}
