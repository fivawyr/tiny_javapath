public boolean headsTailsLoop(boolean[] heads) {
    int streak = 0;
    for (int i = 0; i < heads.length; ++i) {
        if (heads[i]) {
            streak++;
            if (streak == 10) return true;
        } else {
            streak = 0;
        }
    }
    return false;
}
