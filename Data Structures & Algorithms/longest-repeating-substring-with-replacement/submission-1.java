class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;

        for (char ch = 'A'; ch <= 'Z'; ch++) {
            int i = 0;
            int n = k;

            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) != ch) {
                    n--;                       // use a replacement
                }
                while (n < 0) {                // too many, shrink from left
                    if (s.charAt(i) != ch) {
                        n++;                   // get one back
                    }
                    i++;
                }
                max = Math.max(max, j - i + 1);
            }
        }
        return max;
    }
}