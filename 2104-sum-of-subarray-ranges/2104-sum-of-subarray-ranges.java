class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long maxSum = 0, minSum = 0;
        int[] stack = new int[n + 1];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] < nums[i])) {
                int mid = stack[top--];
                int left = top == -1 ? -1 : stack[top];
                maxSum += (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) stack[++top] = i;
        }

        top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] > nums[i])) {
                int mid = stack[top--];
                int left = top == -1 ? -1 : stack[top];
                minSum += (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) stack[++top] = i;
        }

        return maxSum - minSum;
    }
}