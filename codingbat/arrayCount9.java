public int arrayCount9(int[] nums) {
    if (nums == null || nums.length == 0) return 0; //usually throw new Exception
    int count = 0; 
    for (int i = 0; i < nums.length; ++i) {
        if (nums[i] == 9) count ++;
    }
    return count;
}
