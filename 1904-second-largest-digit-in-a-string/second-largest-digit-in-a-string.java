class Solution {
    public int secondHighest(String s) {
        int frst = -1, second = -1;
        for(char a: s.toCharArray()) {
            if(a >= '0' && a <= '9') {
                int digit = a - '0';
                if(frst < digit) {
                    second = frst;
                    frst = digit;
                    // 3 1 2
                }else if(digit < frst) {
                    second = Math.max(second, digit);
                }
            }
        }
        return second;
    }
}