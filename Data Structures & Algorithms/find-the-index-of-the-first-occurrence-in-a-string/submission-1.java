class Solution {
    public int strStr(String haystack, String needle) {
        int n = needle.length();
        for (int i = n; i <= haystack.length(); i ++) {
            if (haystack.substring(i-n, i).equals(needle)) {
                return i-n;
            }
        }
        return -1;
    }
}