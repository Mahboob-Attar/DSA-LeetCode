class Solution {
    public String replaceDigits(String s) {
        char[] result = s.toCharArray();

        for (int i = 1; i < result.length; i += 2) {
            result[i] = (char) (result[i - 1] + (result[i] - '0'));
        }

        return new String(result);
    }
}
