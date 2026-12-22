class Solution {
    public String countAndSay(int n) {
        String term = "1";

        for (int i = 2; i <= n; i++) {
            StringBuilder next = new StringBuilder();
            int j = 0;

            while (j < term.length()) {
                char digit = term.charAt(j);
                int count = 0;

                while (j < term.length() && term.charAt(j) == digit) {
                    count++;
                    j++;
                }

                next.append(count).append(digit);
            }

            term = next.toString();
        }

        return term;
    }
}