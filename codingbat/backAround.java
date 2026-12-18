public String backAround(String str) {
    String last = str.substring(0, str.length()-1);
    return last + str + last; 
}
