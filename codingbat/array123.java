public boolean array123(int[] nums) {
    if (nums == null || nums.length == 0 || nums.length < 3) return false;
    // since we need to nums[i + 2], we also need to adjust my max length condition
    for (int i = 0; i < nums.length - 2; ++i) {
        if (nums[i] == 1 && nums[i + 1] == 2 && nums[i + 2] == 3) return true;
    }
    return false;
}
