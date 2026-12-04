class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;   // peak right side ma che
            } else {
                right = mid;      // peak left side ma che (mid include)
            }
        }
        
        return left;  // peak index
    }
}
