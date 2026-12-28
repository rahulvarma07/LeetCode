class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int ans = 0;
        int[] isOn = new int[n];
        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {
                int v = lights[i];
                isOn[Math.max(0, i - v)]++;
                int lastInd = Math.min(n-1, i + v);
                if(lastInd != n-1) isOn[lastInd+1]--;
            }
        }
        for(int i = 0; i < n; i++) {
            isOn[i] += (i > 0 ? isOn[i-1] : 0);
        }
        int cnt = 0;
        for(int i = 0; i < n; i++) {
            if(isOn[i] == 0) cnt++;
            else {
                ans = ans + (int)Math.ceil(cnt/3.0);
                cnt = 0;
            }
        }
        ans = ans + (int)Math.ceil(cnt/3.0);
        return ans;
    }
}