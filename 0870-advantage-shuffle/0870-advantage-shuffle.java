class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {

        int n = nums1.length;

        Arrays.sort(nums1);

        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums2[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(b[0], a[0]));

        int left = 0;
        int right = n - 1;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {

            if (nums1[right] > arr[i][0]) {
                result[arr[i][1]] = nums1[right];
                right--;
            } 
            else {
                result[arr[i][1]] = nums1[left];
                left++;
            }
        }

        return result;
    }
}