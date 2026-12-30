import java.util.HashMap;

class Solution {
    public int[] twoSumBruteForce(int[] nums, int target) {
        for(int i = 0; i < nums.length; i++){
            for(int k = i + 1; k < nums.length; k++)
            {
                if(nums[i] + nums[k] == target){
                    return new int[] {i, k};
                }
            }
        }
        return null;
    }

    // Time Complexity = O(n²)
    // Space Complexity = O(1)

    public int[] twoSumOptimized(int[] nums, int target){
        HashMap<Integer,Integer> mapa = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            if(mapa.get(target-nums[i]) != null){
                return new int[] {i, mapa.get(target-nums[i])};
            }
            mapa.put(nums[i], i);
        }
        
        return null;
    }
}

// Time Complexity = O(n)
// Space Complexity = O(n)