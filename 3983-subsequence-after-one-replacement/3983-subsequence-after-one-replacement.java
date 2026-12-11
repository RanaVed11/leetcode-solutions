class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Match s from the start of t.
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                prefix[i] = -1;
                // The remaining prefix positions cannot be matched.
                for (int k = i + 1; k < n; k++) {
                    prefix[k] = -1;
                }
                break;
            }

            prefix[i] = j++;
        }

        // Match s from the end of t.
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                suffix[i] = -1;
                for (int k = i - 1; k >= 0; k--) {
                    suffix[k] = -1;
                }
                break;
            }

            suffix[i] = j--;
        }

        // Already a subsequence: no replacement needed.
        if (prefix[n - 1] != -1) return true;

        // Try replacing each character in s.
        for (int i = 0; i < n; i++) {
            boolean leftMatches = (i == 0) || prefix[i - 1] != -1;
            boolean rightMatches = (i == n - 1) || suffix[i + 1] != -1;

            if (!leftMatches || !rightMatches) continue;

            int leftPosition = (i == 0) ? -1 : prefix[i - 1];
            int rightPosition = (i == n - 1) ? m : suffix[i + 1];

            // Need at least one t character between the matched sides
            // for the replaced character.
            if (rightPosition - leftPosition > 1) return true;
        }

        return false;
    }
}