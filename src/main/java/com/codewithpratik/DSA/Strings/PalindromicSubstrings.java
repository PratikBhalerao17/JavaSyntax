package com.codewithpratik.DSA.Strings;

public class PalindromicSubstrings {
    public static int countSubstrings(String s) {
        // Iterate over all substrings
        // call isPalindrome function which will return bool if string is palindrome
        // count the no
        // return the total substrings
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                boolean palindrome = isPalindrome(i,j,s);
                if (palindrome) {
                    count++;
                }
            }
        }
        return count;

    }

    public static boolean isPalindrome(int i, int j,String s) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            else{
                i++;
                j--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String input = "abaabdghhfdfkklk";
//        int count = countSubstrings(input);
        String a = "acvfvf";
        a+='c';
        System.out.println(a);
//        System.out.println(count);
    }
}
