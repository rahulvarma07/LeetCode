class Solution {
    public List<String> getWords(String s) {
        List<String> words = new ArrayList<>();
        StringBuffer word = new StringBuffer("");
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isLetter(ch) || Character.isDigit(ch)) {
                word.append(ch);
            }
            if(i == s.length()-1 || ch == ' '){
                if(word.length() > 0) {
                    words.add(word.toString());
                }
                word.setLength(0);
            }
        }
        return words;
    }
    public String reverseWords(String s) {
        List<String> words = getWords(s);
        StringBuffer ans = new StringBuffer("");
        int n = words.size();
        for(int i = n-1; i >= 0; i--) {
            ans.append(words.get(i));
            if(i != 0) {
                ans.append(' ');
            }
        }
        return ans.toString();
    }
}