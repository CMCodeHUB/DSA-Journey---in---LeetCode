class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int rLen = ransomNote.length();
        int mLen = magazine.length();
        if (rLen > mLen) {
            return false;
        }

        int[] pool = new int[26];
        for (int i = 0; i < mLen; i++) {
            pool[magazine.charAt(i) - 'a']++;
        }

        for (int i = 0; i < rLen; i++) {
            if (--pool[ransomNote.charAt(i) - 'a'] < 0) {
                return false;
            }
        }

        return true;
    }
}