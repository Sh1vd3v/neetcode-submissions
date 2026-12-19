class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {

        unordered_set<int> keys;

        for(auto i : nums){
            if(keys.count(i))
                return true;
            else
                keys.insert(i);
        }

        return false;
    }
};
