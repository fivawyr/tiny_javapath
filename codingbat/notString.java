public String notString(String str) {
    if (str.length() >= 3 && str.substring(0, 3).equals("not")) {
        // length of the first three letters and using a "bit mask" with substring
        return str;
    }
    return "not " + str; 
}
