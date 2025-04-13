public class LongestPalindrome {
    public static void main(String[] args) {
        String input = "bababa";
        String result = longestPalindrome(input);
        
        System.out.println("The largest palindrome substring is: " + result);
    }
    
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    public static String longestPalindrome(String str) {
        int n = str.length();
        if (n == 0) {
            return "";
        }

        String largestPalindrome = "";
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                String substring = str.substring(i, j);
                if (isPalindrome(substring) && substring.length() > largestPalindrome.length()) {
                    largestPalindrome = substring;
                }
            }
        }
        
        return largestPalindrome;
    }
}
