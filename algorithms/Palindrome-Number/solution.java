class Solution {
    public boolean isPalindrome(int x) {
        String xString = Integer.toString(x);
        StringBuilder sb = new StringBuilder(xString);
    
        sb.reverse();

        String reversedInt = sb.toString();
        
        if(reversedInt.equals(xString)) return true;

        return false;
    }
    
    // Time Complexity = O(n)
    // Space Complexity = O(n)

    // TODO: resolver sem converter para string
    public boolean isPalindromeOptimized(int x){
        return true;
    }
}

