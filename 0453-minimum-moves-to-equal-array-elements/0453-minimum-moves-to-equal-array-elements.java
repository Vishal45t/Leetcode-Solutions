class Solution {
    public int minMoves(int[] nums) {
        int min = Integer.MAX_VALUE;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            min = Math.min(min, nums[i]);
            sum += nums[i];
        }

        return sum - (min * nums.length);
    }
}

    //Intuition
    //Instead of incrementing n - 1 elements, think of it as decrementing one element by 1.

    //Both operations have the same effect on the difference between array elements.

    //To make all elements equal with minimum moves:
    //1. Find the minimum element.
    //2. Make every other element equal to the minimum.
    //3. Add up the differences.