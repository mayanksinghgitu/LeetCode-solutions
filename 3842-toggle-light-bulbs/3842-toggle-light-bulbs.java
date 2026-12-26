class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> ans = new HashSet<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int n : bulbs)
            map.put(n, map.getOrDefault(n, 0) + 1);
        for (int n : bulbs) {
            if (map.get(n) % 2 == 1)
                ans.add(n);
        }
        List<Integer> ans1 = new ArrayList<>(ans);
        Collections.sort(ans1);
        return ans1;
    }
}