class Solution {
    public boolean areRotations(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        String text = s1 + s1;
        return kmp(text, s2);
    }

    private boolean kmp(String text, String pat) {
        int[] lps = buildLPS(pat);
        int i = 0, j = 0;

        while (i < text.length()) {
            if (text.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
                if (j == pat.length()) return true;
            } else {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return false;
    }

    private int[] buildLPS(String pat) {
        int[] lps = new int[pat.length()];
        int len = 0, i = 1;

        while (i < pat.length()) {
            if (pat.charAt(i) == pat.charAt(len)) {
                lps[i++] = ++len;
            } else {
                if (len != 0) len = lps[len - 1];
                else lps[i++] = 0;
            }
        }
        return lps;
    }
}
