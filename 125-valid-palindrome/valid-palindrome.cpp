class Solution {
public:
    bool isAlphaNum(char ch) {
        return ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9'));
    }
    bool isPalindrome(string s) {
        int i = 0, j = s.size() - 1;
        while(i < j) {
            // *!aabaa
            if(!isAlphaNum(s[i])) i++;
            else if(!isAlphaNum(s[j])) j--;
            else {
                char chi = s[i], chj = s[j];
                if(chi >= 'A' && chi <= 'Z') chi = 'a' + (chi - 'A');
                if(chj >= 'A' && chj <= 'Z') chj = 'a' + (chj - 'A');
                if(chi != chj) return false;
                i++;
                j--;
            }
        }
        return true;
    }
};