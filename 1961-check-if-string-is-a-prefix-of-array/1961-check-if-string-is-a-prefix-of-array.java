class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for (String st : words) {
            sb.append(st);
            if (sb.length() >= n)
                break;
        }
        String str = sb.toString();
        if (s.length() < str.length() || s.length() > str.length())
            return false;
        for (int i = 0; i < Math.min(n, str.length()); i++) {
            if (str.charAt(i) != s.charAt(i))
                return false;
        }
        return true;

    }
}