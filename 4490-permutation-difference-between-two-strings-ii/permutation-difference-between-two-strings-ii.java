class Solution {
    public long findPermutationDifference(String s, String t) {
        long ans = 0;
        Map<Character, List<Integer>> map = new HashMap<>();
        for(int i = s.length()-1; i >= 0; i--) {
            if(!map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), new ArrayList<>());
            }
            map.get(s.charAt(i)).add(i);
        }
        for(int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            int ind = map.get(ch).remove(map.get(ch).size()-1);
            ans = ans + Math.abs(i - ind);
        }
        return ans;
    }
}