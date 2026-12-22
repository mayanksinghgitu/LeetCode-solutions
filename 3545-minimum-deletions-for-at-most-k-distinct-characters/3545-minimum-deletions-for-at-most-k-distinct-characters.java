class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int sum = 0;
        int remove = map.size() - k;
        for (int i = 0; i < remove; i++) {
            sum += list.get(i);
        }
        return sum;
    }
}