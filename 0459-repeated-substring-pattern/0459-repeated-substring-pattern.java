class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String str = s + s;
        
        String ans = str.substring(1, str.length() - 1);
        
        return ans.contains(s);
    }
}
        
