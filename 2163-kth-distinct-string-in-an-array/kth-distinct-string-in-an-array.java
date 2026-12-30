class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> myMap = new HashMap<>();
        for(String a : arr) {
            myMap.put(a, myMap.getOrDefault(a, 0) + 1);
        }
        int cnt = 0;
        for(String a: arr) {
            if(myMap.get(a) == 1) cnt++;
            if(cnt == k) return a;
        }
        return "";
    }
}