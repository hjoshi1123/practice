class Solution {
    public boolean isPalindrome(String s) {
        char[] strArr = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase().toCharArray();
        int i = 0;
        int j = strArr.length - 1;
        while(i <= j) {
            if(strArr[i] != strArr[j]) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
