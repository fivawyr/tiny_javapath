public int findMax(int[] nums) {

    if (nums == null || nums.length == 0) throw new IllegalArgumentException("nah incorrect man");
    int currentMax = nums[0];
    // could start @0, but my first iteration is already passed to currentMax
    for (int i = 1; i < nums.length; i++) { 
        if (nums[i] > currentMax) {
            currentMax = nums[i];
        }
    }

    return currentMax;
}
