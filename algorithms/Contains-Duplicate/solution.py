class Solution:
    def containsDuplicate(self, nums):
        this_set = set(nums)
        
        return len(nums) > len(this_set)