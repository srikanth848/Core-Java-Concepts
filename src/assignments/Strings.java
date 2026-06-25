package assignments;

import java.util.Arrays;

public class Strings {
	
	public static void main(String args[]) {
		
		// splitting the words based on the delimiters
		String s = "abc@xyz";
		String s_ar[] = s.split("@");
		System.out.println(Arrays.toString(s_ar));
		
		String str = "abc@gmail.com";
		String str_ar1[] = str.split("@");
		System.out.println(Arrays.toString(str_ar1));
		String str_ar2[] = str_ar1[1].split("\\."); // "\\" is used for skipping .
		System.out.println(Arrays.toString(str_ar2));
		
		String names = "Srikanth*Akanksha*Tiggy";
		String names_ar[] = names.split("\\*"); // "\\" is used for skipping *
		System.out.println(Arrays.toString(names_ar));
		
		String sp = "abc,123@xyz";
		System.out.println("First String: " + sp.split(",")[0]);
		System.out.println("Second String: " + sp.split(",")[1].split("@")[0]);
		System.out.println("Third String: " + sp.split(",")[1].split("@")[1]);
		
		
		// replacing " ", "," and "$"
		String nums = "$15, 20, 25";
		System.out.println(nums.replace(", ", "").replace("$", ""));
		
		
		// comparing string by ignoring the case
		String name = "John Kennedy";
		System.out.println(name.contains("john"));
		System.out.println(name.replace("J", "j").contains("john"));
		System.out.println(name.toLowerCase().contains("john"));
		
		
		// reverse a string
		
		// using charAt()
		String strng1 = "Automation", rev_strng = "";
		for (int i = strng1.length()-1; i >= 0; i--) {
			rev_strng += strng1.charAt(i);
		}
		System.out.println("Reversed String is: "+ rev_strng);
		
		// using toCharArray()
		String strng2 = "Welcome", rev_str = "";
		char arr[] = strng2.toCharArray();
		for (int i = arr.length - 1; i >= 0; i--) {
			rev_str += arr[i];
		}
		System.out.println("Reversed String is: " + rev_str);
		
		
		// reverse the words order
		String strng_words = "Selenium Automation with Java";
		String ar[] = strng_words.split(" ");
		System.out.print("Reversed words are: ");
		for (int i = ar.length - 1; i >= 0; i--) {
			System.out.print(ar[i] + " ");
		}
		System.out.print("\n");
		
		// sorting the words in array
		Arrays.sort(ar);
		System.out.println(Arrays.toString(ar));
		System.out.println("Number of words: " + ar.length);
		
		
		// Palindrome
		String str_pal = "MadaM", rev_strpal = "";
		for (int i = str_pal.length()-1; i >= 0; i--) {
			rev_strpal += str_pal.charAt(i);
		}
		if (str_pal.equals(rev_strpal))
			System.out.println("Palindrome");
		else
			System.out.println("Not a Palindrome");
		
		
		// remove white spaces
		String str_spaces = " W el c ome";
		System.out.println(str_spaces.replace(" ",""));
		
		
		// remove all junk or special characters
		String str_junkChar = "Sri$%*k*%^(an&&)@th&&123";
		System.out.println(str_junkChar.replaceAll("[^a-zA-Z0-9]","")); // [^a-zA-Z0-9] is regular expression
		
		
		// occurrence count of a character
		String str_occur = "Weeelcooooommeeeee";
		
		// using for loop
		char repeated_char = 'o';
		int count = 0;
		for (int i = str_occur.length()-1; i >= 0; i--) {
			if (repeated_char == str_occur.charAt(i))
				count++;
		}
		System.out.println(repeated_char + " occurred " + count + " times");
		
		// using replace() and length()
		String repeated_str = "e";
		System.out.println(repeated_str + " occurred " + (str_occur.length() - str_occur.replace(repeated_str, "").length()) + " times");
		
		
		// print h3j2d2k2e1o3w4p3n1b2u3q4
		String letters = "hhjdkkeooowwpppjdhnbbwwuquuqqq", letter_num_occur = "";
		for (int i = 0; i < letters.length(); i++) {
			int letter_occur = 0;
			if (!letter_num_occur.contains(String.valueOf(letters.charAt(i)))) {
				for (int j = i; j < letters.length(); j++) {
					if (letters.charAt(i)==letters.charAt(j))
						letter_occur++;
				}
			letter_num_occur = letter_num_occur + letters.charAt(i) + letter_occur;
			}

		}			
			
		System.out.println(letter_num_occur);
		
		
		// Print vowels in a string
		String str_vowels = "Automation Engineering";
		int vowel_count = 0;
		System.out.print("Vowels in the string are: ");
		for (int i = 0; i < str_vowels.length(); i++) {
			char ch = str_vowels.charAt(i);
			if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
				vowel_count++;
				System.out.print(ch + " ");
			}
		}
		System.out.println("\nNumber of vowels: " + vowel_count);
		
		
		// Print consonants in a string
		int consonant_count = 0;
		System.out.print("Consonants in the string are: ");
		for (int i = 0; i < str_vowels.length(); i++) {
			char ch = str_vowels.charAt(i);
			if ((ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') && !(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')) {
				consonant_count++;
				System.out.print(ch + " ");
			}
		}
		System.out.println("\nNumber of consonants: " + consonant_count);
		
		
		// Print digits in a string
		int digit_count = 0;
		System.out.print("Digits in the string are: ");
		for (int i = 0; i < letter_num_occur.length(); i++) {
			char ch = letter_num_occur.charAt(i);
			if (ch >= '0' && ch <= '9') {
				digit_count++;
				System.out.print(ch + " ");
			}
		}
		System.out.println("\nNumber of digits: " + digit_count);
		
		
		// Print special characters in a string
		// use str_vowels string
		int specialchar_count = 0;
		System.out.print("Special characters in the string are: ");
		for (int i = 0; i < str_junkChar.length(); i++) {
			char ch = str_junkChar.charAt(i);
			if (!(ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') && !(ch >= '0' && ch <= '9')) {
				specialchar_count++;
				System.out.print(ch + " ");
			}
		}
		System.out.println("\nNumber of special characters: " + specialchar_count);
		
		System.out.println(str_junkChar.replaceAll("[a-zA-Z0-9]",""));
		
		
		// Find largest and smallest word in a string
		String str_largest_smallest = "Selenium Automation with Java and Python";
		String str_arr[] = str_largest_smallest.split(" ");
		String largest_word = str_arr[0], smallest_word = str_arr[0];
		for (String word: str_arr) {
			if (word.length() > largest_word.length())
				largest_word = word;
			else if (word.length() < smallest_word.length())
				smallest_word = word;
		}
		System.out.println("Largest word: " + largest_word);
		System.out.println("Smallest word: " + smallest_word);
		
		
		// Count number of words in a string
		String str_wordcount = "Selenium Automation with Java and Python";
		String str_wordarr[] = str_wordcount.split(" ");
		System.out.println("Number of words in the string: " + str_wordarr.length);
		
		
		// reverse each word in a string
		String str_reverseeachword = "Selenium Automation with Java";
		String str_reverseeachword_arr[] = str_reverseeachword.split(" ");
		System.out.print("Reversed each word: ");
		for (String word: str_reverseeachword_arr) {
			String rev_word = "";
			for (int i = word.length()-1; i >= 0; i--) {
				rev_word += word.charAt(i);
			}
			System.out.print(rev_word + " ");
		}
		
		
		// check if two strings are anagrams
		String str_anagram1 = "Listen";
		String str_anagram2 = "Silent";
		if (str_anagram1.length() == str_anagram2.length()) {
			for (int i = 0; i < str_anagram1.length(); i++) {
				char ch = str_anagram1.toLowerCase().charAt(i);
				if (!str_anagram2.toLowerCase().contains(String.valueOf(ch))) {
					System.out.println("Not Anagrams");
				}
			}
			System.out.println("\nAnagrams");
		} 
		else {
			System.out.print("\nNot Anagrams");
		}
		
		
		// alternate method
		String s1 = "Triangle";
		String s2 = "Integral";
		char s1_arr[] = s1.toLowerCase().toCharArray();
		char s2_arr[] = s2.toLowerCase().toCharArray();
		Arrays.sort(s1_arr);
		Arrays.sort(s2_arr);
		if (Arrays.equals(s1_arr, s2_arr))
			System.out.println("Anagrams");
		else
			System.out.println("Not Anagrams");
		
		
		// upper case to lower case --> vice versa
		// using StringBuffer or StringBuilder
		String str_viceVersa = "sRIkaNtH iS goOd BOy";
		System.out.println(str_viceVersa);
		StringBuffer result_viceVersa = new StringBuffer(str_viceVersa.length());
		for(char ch: str_viceVersa.toCharArray()) {
			if(Character.isLowerCase(ch))
				result_viceVersa.append(Character.toUpperCase(ch));
			else if(Character.isUpperCase(ch))
				result_viceVersa.append(Character.toLowerCase(ch));
			else
				result_viceVersa.append(ch);
		}
		System.out.println(result_viceVersa);
		
		// using String
		String str_vice = "tIgGY iS goOd BOy";
		System.out.println(str_vice);
		String result_Versa = "";
		for(char ch: str_vice.toCharArray()) {
			if(Character.isLowerCase(ch))
				result_Versa += Character.toUpperCase(ch);
			else if(Character.isUpperCase(ch))
				result_Versa += Character.toLowerCase(ch);
			else
				result_Versa += ch;
		}
		System.out.println(result_Versa);
	}

}
