public int searchLoop(int[] nums, int target) {
    for (int i = 0; i < nums.length; ++i) {
        if (nums[i] == nums[target]) return i;
    }
    return -1; // if the target was not in the array
}
