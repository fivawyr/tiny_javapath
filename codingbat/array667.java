public int array667(int nums[]) {
    if (nums == null) throw new IllegalArgumentException(""); //|| nums.length == 0
    int target = 0;
    for (int i = 0; i < nums.length - 1; ++i) { // since I do nums[i + 1]!
        if (nums[i] == 6 && (nums[i + 1] == 6 || nums[i + 1] == 7)) target++;
    }
    return target;
}
