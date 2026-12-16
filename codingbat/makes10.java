// one of them is 10 or the sum is 1ß
public boolean makes10(int a, int b) {
    int sum = a + b;
    if (sum == 10) return true;
    if (a == 10 || b == 10) return true;
    else {
        return false;
    }
}
