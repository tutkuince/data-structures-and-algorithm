package io.tince.interview_prep.two_pointers;

/**
 * Valid Palindrome (LC 125).
 * <p>
 * Given a string s, return true if it is a palindrome after converting all uppercase letters to lowercase and removing all non-alphanumeric characters.
 * Otherwise return false.
 * <p>
 * "A man, a plan, a canal: Panama" → true
 * "race a car" → false
 * " " → true
 */
public class ValidPalindrome {
    static void main() {
        String str1 = "A man, a plan, a canal: Panama";
        String str2 = "race a car";
        System.out.println(isPalindromeReversed(str1));
        System.out.println(isPalindromeReversed(str2));
        System.out.println(isPalindromeReversed(" "));
        System.out.println(isPalindromeReversed("0P"));
        System.out.println(isPalindromeReversed(".,"));

    }

    public static boolean isPalindromeReversed(String s) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                stringBuilder.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        String cleaned = stringBuilder.toString();
        String reversedString = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversedString);
    }

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            } else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            } else {
                char leftChar = Character.toLowerCase(s.charAt(left));
                char rightChar = Character.toLowerCase(s.charAt(right));
                if (leftChar != rightChar) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}
