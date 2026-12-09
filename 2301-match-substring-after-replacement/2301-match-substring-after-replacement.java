class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            can[i][i] = true;
        }
        for (char[] m : mappings) {
            can[m[0]][m[1]] = true;
        }
        for (int i = 0; i <= s.length() - sub.length(); i++) {
            boolean match = true;
            for (int j = 0; j < sub.length(); j++) {
                if (!can[sub.charAt(j)][s.charAt(i + j)]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }
        return false;
    }
}