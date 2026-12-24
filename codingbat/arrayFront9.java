public boolean arrayFront9(int[] nums) {
    if (nums == null || nums.length == 0) return false;
    int limit = Math.min(nums.length, 4);
    for (int i = 0; i < limit; ++i) {
        if (nums[i] == 9) return true;
    }
    return false;
}
