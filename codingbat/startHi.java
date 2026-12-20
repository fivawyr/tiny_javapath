public boolean startHi(String str) {
    if (str.length() < 2) return false;
    String firstTwos = str.substring(0, 2);
    if (firstTwos.equals("hi")) return true;
    return false;
}
