class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> myMap = new HashMap<>();
        int maxx = 0, n = edges.length;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < 2; j++) {
                myMap.put(edges[i][j], 
                    myMap.getOrDefault(edges[i][j], 0) + 1
                );
                maxx = Math.max(maxx, myMap.get(edges[i][j]));
            }
        }
        for(Map.Entry<Integer, Integer> entry : myMap.entrySet()) {
            if(entry.getValue() == maxx) {
                return entry.getKey();
            }
        }
        return -1;
    }
}