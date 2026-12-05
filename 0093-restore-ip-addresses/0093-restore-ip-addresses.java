class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), ans);
        return ans;
    }

    private void backtrack(String s, int index, List<String> parts, List<String> ans) {
        if (parts.size() == 4) {
            if (index == s.length()) {
                ans.add(String.join(".", parts));
            }
            return;
        }

        for (int len = 1; len <= 3 && index + len <= s.length(); len++) {
            String part = s.substring(index, index + len);

            if (part.length() > 1 && part.charAt(0) == '0') {
                continue;
            }

            int num = Integer.parseInt(part);

            if (num > 255) {
                continue;
            }

            parts.add(part);
            backtrack(s, index + len, parts, ans);
            parts.remove(parts.size() - 1);
        }
    }
}