public int smallesElement(int[] values) {
    int minIdx;
    for(int i = 0; i <values.length; ++i) {
        if (values[i] < values[minIdx]) return minIdx = i;
    }
    return minIdx;
}
