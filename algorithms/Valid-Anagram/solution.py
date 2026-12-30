class Solution:
    def isAnagram(self, s, t):
        sorted_string1 = sorted(s)
        sorted_string2 = sorted(t)

        return sorted_string1 == sorted_string2

#   Time Complexity = O(n log n)
#   Space Complexity = O(n)