public String missingChar(String str, int n) {
    // remove char @ index n -> no need to check if n is valid
        String left = str.substring(0, n);
        String right = str.substring(n + 1, str.length()); // n + 1, since I want to go to the next char 
        return left + right;
}
