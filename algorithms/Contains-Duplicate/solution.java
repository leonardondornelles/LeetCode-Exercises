import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int count = 0;
        for(int num : nums){
            set.add(num);
        }
        if(nums.length > set.size()) return true; 

        return false;
    }
}

// Time Complexity = O(n)
// Space Complexity = O(n)
