class Solution {
    public int searchInsert(int[] nums, int target) {
        //[1,3,5,6] -> 2
        //[]

        int esq = 0;
        int dir = nums.length - 1;

        while(esq <= dir){
                int meio = (esq + dir) / 2;

                if(nums[meio] == target){
                    return meio;
                } else if (nums[meio] < target){
                    esq = meio + 1;
                } else {
                    dir = meio - 1;
                }

            }
            return esq;
        }   
    }

    // Time Complexity = O(LogN)
    // Space Complexity = O(1)