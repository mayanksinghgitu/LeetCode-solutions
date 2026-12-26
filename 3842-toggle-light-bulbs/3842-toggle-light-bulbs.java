class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> ans = new HashSet<>();
        for (int n : bulbs) {
            if (ans.contains(n)) {
                ans.remove(n);
            } else {
                ans.add(n);
            }
        }
        List<Integer> ans1 = new ArrayList<>(ans);
        Collections.sort(ans1);

        return ans1;
    }
}