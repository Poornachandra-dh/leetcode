
class Solution {
    public int countSubstrings(String s) {

        int n = s.length();
        int count = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                int left = i;
                int right = j;

                boolean isPalindrome = true;

                while (left < right) {

                    if (s.charAt(left) != s.charAt(right)) {
                        isPalindrome = false;
                        break;
                    }

                    left++;
                    right--;
                }

                if (isPalindrome) {
                    count++;
                }
            }
        }

        return count;
    }
}
