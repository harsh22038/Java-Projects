package com.javastringoperations;
import java.util.*;

public class InterviewProblems {
	
	//Checking Palindrome of a String
	public static boolean isPalindrome(String str) {
		int i=0, j=str.length()-1;
		while(i<j) {
			if(str.charAt(i++)!=str.charAt(j--)) return false;
		}
		return true;
	}
	
    //For cleaned palindrome check
	 public static boolean isCleanPalindrome(String input) {
	        String cleaned = input.replaceAll("[^a-zA-Z]", "").toLowerCase();
	        int left = 0;
	        int right = cleaned.length() - 1;

	        while (left < right) {
	            if (cleaned.charAt(left) != cleaned.charAt(right)) {
	                return false;
	            }
	            left++;
	            right--;
	        }
	        return true;
	    }
	
	//checking Anagram for a String
	public static boolean isAnagram(String s1, String s2) {
		//This line converts your string s1 to character array....
		char[] a = s1.replaceAll("\\s"," ").toLowerCase().toCharArray();
		char[] b = s2.replaceAll("\\s"," ").toLowerCase().toCharArray();
		//This line will sort you character array....
		Arrays.sort(a);
		Arrays.sort(b);
		//This check whether character array a and b are same....
		return Arrays.equals(a, b);
	}
	
	//Anagram second method
	    public static boolean checkAnagrams(String str1, String str2) {
	        if (str1.length() != str2.length())
	            return false;

	        str1 = str1.toLowerCase();
	        str2 = str2.toLowerCase();

	        int[] count = new int[26];

	        for (int i = 0; i < str1.length(); ++i) {
	            count[str1.charAt(i) - 'a']++;
	            count[str2.charAt(i) - 'a']--;
	        }

	        for (int i = 0; i < count.length; ++i) {
	            if (count[i] != 0)
	                return false;
	        }

	        return true;
	    }
	    
	//Function to find the length of longest Substring
	public static int LengthOfLongestSubstring(String s) {
		Set<Character> set = new HashSet<>();
		int i=0,j=0,max=0;
		while(j<s.length()) {
			if(!set.contains(s.charAt(j))) {
				set.add(s.charAt(j++));
				max=Math.max(max, set.size());
			}
			else {
				set.remove(s.charAt(i++));
			}
		}
		return max;
	}
	
	//Runner code or main function
	public static void main(String[] args) {
		System.out.println("Is 'madam' a palindrome: "+isPalindrome("madam"));
        System.out.println("Is palindrome: " + isCleanPalindrome("Ab^CdcBa"));
        System.out.println("Is palindrome: " + isCleanPalindrome("Hello@#*&World"));
		System.out.println("Are 'listen' and 'silent' anagrams? "+isAnagram("listen","silent"));
		System.out.println("Are Hello and World Anagrams? "+isAnagram("Hello","World"));
		System.out.println(checkAnagrams("hello", "world")); 
		System.out.println("Length of the longest substring without repeat: "+LengthOfLongestSubstring("abcabcbb"));
	}

}
