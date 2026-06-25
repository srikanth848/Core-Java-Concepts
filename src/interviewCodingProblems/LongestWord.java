package interviewCodingProblems;

import java.util.ArrayList;

// find longest word from the sentence
class LongestWord {
	
	public static void main(String[] args) {
		String sentence = "Java Selenium Cypress Playwright";
		String ar[] = sentence.split(" ");
		//System.out.println(Arrays.toString(ar));
		String longWord = "";
		for(String word:ar) {
			if(word.length() > longWord.length()) {
				longWord = word;
			}
		}
		System.out.println(longWord);
	}

}

// find longest words from the sentence
class LongestWords {
	
	public static void main(String[] args) {
		String sentence = "Java Seleniumqa Cypress Playwright";
		String ar[] = sentence.split("\\s");
		//System.out.println(Arrays.toString(ar));
		ArrayList<String> words = new ArrayList<String>();
		int maxLength = 0;
		for(String word:ar) {
			int wordLength = word.length();
			if(wordLength > maxLength) {
				maxLength = wordLength;
				words.clear();
				words.add(word);
			}
			else if(wordLength == maxLength) {
				words.add(word);
			}
		}
		System.out.println(words);
	}
}
