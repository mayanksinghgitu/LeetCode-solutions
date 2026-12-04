class Solution {
    public int firstMatchingIndex(String s) {
        for(int i=0;i<s.length();i++){
            char l=s.charAt(i);
            char r=s.charAt(s.length() - i - 1);
            if(l==r) return i;
        }
        return -1;      
        
    }
}